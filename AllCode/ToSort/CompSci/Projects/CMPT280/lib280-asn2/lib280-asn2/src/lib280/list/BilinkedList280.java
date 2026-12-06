//Corbin Knipfel, crk909, 11232884

package lib280.list;


import lib280.base.BilinearIterator280;
import lib280.base.CursorPosition280;
import lib280.base.Pair280;
import lib280.exception.*;

import java.util.concurrent.BlockingDeque;

/**	This list class incorporates the functions of an iterated 
	dictionary such as has, obtain, search, goFirst, goForth, 
	deleteItem, etc.  It also has the capabilities to iterate backwards 
	in the list, goLast and goBack. */
public class BilinkedList280<I> extends LinkedList280<I> implements BilinearIterator280<I>
{
	/* 	Note that because firstRemainder() and remainder() should not cut links of the original list,
		the previous node reference of firstNode is not always correct.
		Also, the instance variable prev is generally kept up to date, but may not always be correct.  
		Use previousNode() instead! */

	/**	Construct an empty list.
		Analysis: Time = O(1) */
	public BilinkedList280()
	{
		super();
	}

	/**
	 * Create a BilinkedNode280 this Bilinked list.  This routine should be
	 * overridden for classes that extend this class that need a specialized node.
	 * @param item - element to store in the new node
	 * @return a new node containing item
	 */
	@Override
	protected BilinkedNode280<I> createNewNode(I item)
	{
//		BilinkedNode280<I> newNode = new BilinkedNode280<I>(item);
		return new BilinkedNode280<I>(item);
	}

	/**
	 * Insert element at the beginning of the list
	 * @param x item to be inserted at the beginning of the list 
	 */
	@Override
	public void insertFirst(I x) 
	{
		BilinkedNode280<I> newItem = createNewNode(x);
		newItem.setNextNode(this.head);

		//If the list is empty, the tail will be this node
		if( this.isEmpty() ) this.tail = newItem;
		else {
			//If the cursor is pointing to the first node, prevPosition should be updated
			if(this.position == this.head) this.prevPosition = newItem;

			//Either way, the previous head should be updated to have its previous reference point to the new node
			((BilinkedNode280<I>)this.head).setPreviousNode(newItem);
		}

		//Finally update the lists head to point to this new node
		this.head = newItem;
	}

	/**
	 * Insert element at the beginning of the list
	 * @param x item to be inserted at the beginning of the list 
	 */
	public void insert(I x) 
	{
		this.insertFirst(x);
	}

	/**
	 * Insert an item before the current position.
	 * @param x - The item to be inserted.
	 */
	public void insertBefore(I x) throws InvalidState280Exception {
		if( this.before() ) throw new InvalidState280Exception("Cannot insertBefore() when the cursor is already before the first element.");
		
		// If the item goes at the beginning or the end, handle those special cases.
		if( this.head == position ) {
			insertFirst(x);  // special case - inserting before first element
		}
		else if( this.after() ) {
			insertLast(x);   // special case - inserting at the end
		}
		else {
			// Otherwise, insert the node between the current position and the previous position.
			BilinkedNode280<I> newNode = createNewNode(x);
			newNode.setNextNode(position);
			newNode.setPreviousNode((BilinkedNode280<I>)this.prevPosition);
			prevPosition.setNextNode(newNode);
			((BilinkedNode280<I>)this.position).setPreviousNode(newNode);
			
			// since position didn't change, but we changed it's predecessor, prevPosition needs to be updated to be the new previous node.
			prevPosition = newNode;			
		}
	}
	
	
	/**	Insert x before the current position and make it current item. <br>
		Analysis: Time = O(1)
		@param x item to be inserted before the current position */
	public void insertPriorGo(I x) 
	{
		this.insertBefore(x);
		this.goBack();
	}

	/**	Insert x after the current item. <br>
		Analysis: Time = O(1) 
		@param x item to be inserted after the current position */
	public void insertNext(I x) 
	{
		if (isEmpty() || before())
			insertFirst(x); 
		else if (this.position==lastNode())
			insertLast(x); 
		else if (after()) // if after then have to deal with previous node  
		{
			insertLast(x); 
			this.position = this.prevPosition.nextNode();
		}
		else // in the list, so create a node and set the pointers to the new node 
		{
			BilinkedNode280<I> temp = createNewNode(x);
			temp.setNextNode(this.position.nextNode());
			temp.setPreviousNode((BilinkedNode280<I>)this.position);
			((BilinkedNode280<I>) this.position.nextNode()).setPreviousNode(temp);
			this.position.setNextNode(temp);
		}
	}

	/**
	 * Insert a new element at the end of the list
	 * @param x item to be inserted at the end of the list 
	 */
	@Override
	public void insertLast(I x) 
	{
		//If empty, will have same functionality as insertFirst
		if(this.isEmpty()) insertFirst(x);
		else{
			BilinkedNode280<I> newNode = createNewNode(x);

			//Set next and previous node references for this node and the previous tail
			newNode.setPreviousNode((BilinkedNode280<I>)this.tail);
			this.tail.setNextNode(newNode);

			//If the cursor in pointing to after the list, it's prevPosition should now be this newNode
			if(this.after()) prevPosition = newNode;

			//Updates tail to the new Node
			this.tail = newNode;
		}
	}

	/**
	 * Delete the item at which the cursor is positioned
	 * @precond itemExists() must be true (the cursor must be positioned at some element)
	 */
	public void deleteItem() throws NoCurrentItem280Exception
	{
		if(!this.itemExists()) throw new NoCurrentItem280Exception("Cannot delete an item if the cursor is not pointing to one.");

		//Use deleteFirst and deleteLast if the cursor is pointing one of those
		if(this.position == this.head) {
			deleteFirst();
			this.position = this.head;
		}
		else if(this.position == this.tail){
			deleteLast();
		}
		else{
			//If here, then we need to delete the current node, and we know that there are nodes on either side
			if(this.position != this.head)this.prevPosition.setNextNode(this.position.nextNode);
			if(this.position != this.tail) ((BilinkedNode280)this.position.nextNode).setPreviousNode((BilinkedNode280)this.prevPosition);

			//In LinkedList280, the design was to move the cursor to the nextNode, so this will be my design as well
			this.position = this.position.nextNode();
		}
	}

	
	@Override
	public void delete(I x) throws ItemNotFound280Exception {
		if( this.isEmpty() ) throw new ContainerEmpty280Exception("Cannot delete from an empty list.");

		// Save cursor position
		LinkedIterator280<I> savePos = this.currentPosition();
		
		// Find the item to be deleted.
		search(x);
		if( !this.itemExists() ) throw new ItemNotFound280Exception("Item to be deleted wasn't in the list.");

		// If we are about to delete the item that the cursor was pointing at,
		// advance the cursor in the saved position, but leave the predecessor where
		// it is because it will remain the predecessor.
		if( this.position == savePos.cur ) savePos.cur = savePos.cur.nextNode();
		
		// If we are about to delete the predecessor to the cursor, the predecessor 
		// must be moved back one item.
		if( this.position == savePos.prev ) {
			
			// If savePos.prev is the first node, then the first node is being deleted
			// and savePos.prev has to be null.
			if( savePos.prev == this.head ) savePos.prev = null;
			else {
				// Otherwise, Find the node preceding savePos.prev
				LinkedNode280<I> tmp = this.head;
				while(tmp.nextNode() != savePos.prev) tmp = tmp.nextNode();
				
				// Update the cursor position to be restored.
				savePos.prev = tmp;
			}
		}
				
		// Unlink the node to be deleted.
		if( this.prevPosition != null)
			// Set previous node to point to next node.
			// Only do this if the node we are deleting is not the first one.
			this.prevPosition.setNextNode(this.position.nextNode());
		
		if( this.position.nextNode() != null )
			// Set next node to point to previous node 
			// But only do this if we are not deleting the last node.
			((BilinkedNode280<I>)this.position.nextNode()).setPreviousNode(((BilinkedNode280<I>)this.position).previousNode());
		
		// If we deleted the first or last node (or both, in the case
		// that the list only contained one element), update head/tail.
		if( this.position == this.head ) this.head = this.head.nextNode();
		if( this.position == this.tail ) this.tail = this.prevPosition;
		
		// Clean up references in the node being deleted.
		this.position.setNextNode(null);
		((BilinkedNode280<I>)this.position).setPreviousNode(null);
		
		// Restore the old, possibly modified cursor.
		this.goPosition(savePos);
		
	}
	/**
	 * Remove the first item from the list.
	 * @precond !isEmpty() - the list cannot be empty
	 */
	public void deleteFirst() throws ContainerEmpty280Exception
	{
		if(this.isEmpty()) throw new ContainerEmpty280Exception("Cannot delete an item if the list is empty");

		//If the list only had one element, set the tail to null. Otherwise, remove reference to the deleted node
		if(this.head == this.tail) {
			this.tail = null;
			this.position = null;
			this.head = null;
		}
		//Otherwise delete the first node and delete the reference to the previous node

		//If the position was the head, update it to next node
		else if (this.position == this.head) {
			this.position = this.position.nextNode;
			this.head.setNextNode(null);
			((BilinkedNode280)this.position).setPreviousNode(null);
			this.head = this.position;
		}
		//Otherwise, remove the first node and update correct references
		else {
			this.head = this.head.nextNode;
			((BilinkedNode280)this.head).previousNode.setNextNode(null);
			((BilinkedNode280)this.head).setPreviousNode(null);

			//Sets the prev position of the cursor to whatever is now the previous node
			if(this.position == this.head) this.prevPosition = null;
		}

		//Ensures cursor still points correctly
		if(this.after()) this.prevPosition = this.tail;
	}

	/**
	 * Remove the last item from the list.
	 * @precond !isEmpty() - the list cannot be empty
	 */
	public void deleteLast() throws ContainerEmpty280Exception
	{
		if(this.isEmpty()) throw new ContainerEmpty280Exception("Cannot delete an item if the list is empty");

		//If the list only had one element, set the tail to null. Otherwise, remove reference to the deleted node
		if(this.head == this.tail) {
			this.tail = null;
			this.position = null;
			this.head = null;
		}
		//Otherwise check if the cursor pointed to the last node
		else if(this.position == this.tail){
			this.tail = ((BilinkedNode280)this.tail).previousNode;
			((BilinkedNode280)this.position).setPreviousNode(null);
			this.tail.setNextNode(null);

			//The position will now be after the list, so set it to null
			this.position = null;
		}
		//Otherwise just delete the last node and update tail
		else{
			this.tail = ((BilinkedNode280)this.tail).previousNode;
			((BilinkedNode280)this.tail.nextNode).setPreviousNode(null);
			this.tail.setNextNode(null);
		}

		//If the position was after, then set the prevPosition to the new tail
		if(this.after()) this.prevPosition = this.tail;
	}

	
	/**
	 * Move the cursor to the last item in the list.
	 * @precond The list is not empty.
	 */
	public void goLast() throws ContainerEmpty280Exception
	{
		if(this.isEmpty()) throw new ContainerEmpty280Exception("Cannot go to last node if the list contains no nodes");

		this.position = this.tail;
		this.prevPosition = ((BilinkedNode280)this.tail).previousNode;
	}
  
	/**	Move back one item in the list. 
		Analysis: Time = O(1)
		@precond !before() 
	 */
	public void goBack() throws BeforeTheStart280Exception
	{
		if(this.before()) throw new BeforeTheStart280Exception("Cannot go back if already before the list");

		this.position = this.prevPosition;
		if(position != null) prevPosition = ((BilinkedNode280)position).previousNode;
	}

	/**	Iterator for list initialized to first item. 
		Analysis: Time = O(1) 
	*/
	public BilinkedIterator280<I> iterator()
	{
		return new BilinkedIterator280<I>(this);
	}

	/**	Go to the position in the list specified by c. <br>
		Analysis: Time = O(1) 
		@param c position to which to go */
	@SuppressWarnings("unchecked")
	public void goPosition(CursorPosition280 c)
	{
		if (!(c instanceof BilinkedIterator280))
			throw new InvalidArgument280Exception("The cursor position parameter" 
					    + " must be a BilinkedIterator280<I>");
		BilinkedIterator280<I> lc = (BilinkedIterator280<I>) c;
		this.position = lc.cur;
		this.prevPosition = lc.prev;
	}

	/**	The current position in this list. 
		Analysis: Time = O(1) */
	public BilinkedIterator280<I> currentPosition()
	{
		return  new BilinkedIterator280<I>(this, this.prevPosition, this.position);
	}

	
  
	/**	A shallow clone of this object. 
		Analysis: Time = O(1) */
	public BilinkedList280<I> clone() throws CloneNotSupportedException
	{
		return (BilinkedList280<I>) super.clone();
	}


	/* Regression test. */
	public static void main(String[] args) {

	//Setting up empty lists to test with
	BilinkedList280<Integer> BLinkEmpty = new BilinkedList280<>();

	//
	//Testing createNode on it's own is not easy, so I will test it by testing insertFirst() since it is used in that method
	//TESTING insertFirst
	//

	BilinkedList280<Integer> BLinkMultiple = new BilinkedList280<>();

	//Will put 3 items in, and afterwards ensure that the order is correct
	BLinkMultiple.insertFirst(5);
	BLinkMultiple.insertFirst(3);
	BLinkMultiple.insertFirst(7);

	//Current order should be 7, 3, 5.  Test this using position to go over the list
	BLinkMultiple.goFirst();
	if (BLinkMultiple.item() != 7) System.out.println("Error in insertFirst. First node should contain 7, but does not");
	BLinkMultiple.goForth();
	if (BLinkMultiple.item() != 3) System.out.println("Error in insertFirst. Second node should contain 3, but does not");
	BLinkMultiple.goForth();
	if (BLinkMultiple.item() != 5) System.out.println("Error in insertFirst. Second node should contain 5, but does not");
	BLinkMultiple.goForth();
	if (!BLinkMultiple.after()) System.out.println("Error in insertFirst. Should have only inserted 3 items but must be extra");

	//Testing that cursor is placed to before if the list was empty. Also test head and tail
	BLinkEmpty.insertFirst(4);
	if(!BLinkEmpty.before()) System.out.println("Error in insertFirst. Cursor moved from before position on insertion on empty list");
	if(BLinkEmpty.head != BLinkEmpty.tail) System.out.println("Error in insertFirst. After insertion on empty list tail and head should be equal");

	//Testing cursor correctness after insertion if position is pointed to the current head
	BLinkEmpty.goFirst();
	BLinkEmpty.insertFirst(2);
	//Check that cursor still on previous head and prevPosition is updated
	if(BLinkEmpty.item() != 4) System.out.println("Error found in insertFirst. Cursor pointing to node on head was moved elsewhere");
	if(BLinkEmpty.prevPosition != BLinkEmpty.head) System.out.println("Error found in insertFirst. Cursors previous position should be head but is not");
	//Check that head is updated
	if(BLinkEmpty.head.item() != 2) System.out.println("Error found in insertFirst. Head was not updated after insertion");

	//Testing that insertion when cursor in middle does not incorrectly update cursor
	BLinkMultiple.goFirst();  //Contains 7, 3, 5 as items in nodes
	BLinkMultiple.goForth();  // Move cursor to point at 3, with previous 7
	BLinkMultiple.insertFirst(20); //Place a node with 20 at the start of the list
	//Check that cursor unchanged and head is new entry
	if (BLinkMultiple.item() != 3) System.out.println("Error found in insertFirst. Cursor was not pointing to head and was erroneously moved");
	if (BLinkMultiple.prevPosition.item() != 7) System.out.println("Error found in insertFirst. Cursors previous position was updated when it should not have been");
	if (BLinkMultiple.head.item() != 20) System.out.println("Error found in insertFirst. Head not pointing to item inserted at front");


	//
	//TESTING insertLast()
	//
	BLinkEmpty = new BilinkedList280<>(); //Resets BLinkEmpty to be empty once again

	//Testing on empty (Only need 1 test because it should just call insertFirst)
	BLinkEmpty.insertLast(51);
	if(BLinkEmpty.head.item() != 51) System.out.println("Error found in insertLast. Inserting on empty list did not set head to first item");
	if(BLinkEmpty.tail.item() != 51) System.out.println("Error found in insertLast. Inserting on empty list did not set tail to first item");
	if(!BLinkEmpty.before()) System.out.println("Error found in insertLast. Inserting into empty list did not set the cursor to before");

	//Testing on list with one entry
	//When cursor is after, prevPosition should be updated
	BLinkEmpty.goAfter();
	BLinkEmpty.insertLast(41);
	if(BLinkEmpty.prevPosition.item() != 41) System.out.println("Error found in insertLast. Cursor was after and did not update to new last node");
	if(BLinkEmpty.tail.item() != 41) System.out.println("Error found in insertLast. Tail was not updated to new last element of the list");

	//If cursor not after, it should be unchanged, and links should be created between the old tail and the new one in nextNode and previousNode
	BLinkEmpty.goFirst(); //Move cursor to first element
	BLinkEmpty.insertLast(13); //Should now be 51, 41, 13
	if(BLinkEmpty.item() != 51) System.out.println("Error found in insertLast. Cursor position was changed incorrectly");
	if(BLinkEmpty.prevPosition != null) System.out.println("Error found in insertLast. Cursor prevPosition was set incorrectly");
	//Testing links between old tail and new
	BLinkEmpty.goForth(); //Sets cursor to old tail
	if(BLinkEmpty.position.nextNode() != BLinkEmpty.tail) System.out.println("Error found in insertLast. Old tail does not have nextNode set to the new node");
	if(((BilinkedNode280)BLinkEmpty.tail).previousNode != BLinkEmpty.position) System.out.println("Error found in insertLast. Tail does not have previous node set correctly");

	//
	//TESTING deleteFirst()
	//

	BLinkEmpty = new BilinkedList280<>(); //Resets BLinkEmpty to be empty once again
	//This should throw an exception if the list is empty. This should be first test
	try{
		BLinkEmpty.deleteFirst();
		System.out.println("Error found in deleteFirst. Should have thrown error since list was empty, but did not.");
	}
	catch(Exception e){
	}

	//Test with single entry in the list. Should delete it and leave cursor in before position
	BilinkedList280<Integer> BLinkDelete = new BilinkedList280<>();
	BLinkDelete.insert(25);
	if(BLinkDelete.head.item() != 25) System.out.println("Error in setup for testing. insert() must not have worked");
	BLinkDelete.deleteFirst(); //Should now be empty
	if(BLinkDelete.head != null || BLinkDelete.tail != null) System.out.println("Error found in deleteFirst. Head and Tail should both be null but are not");
	if(!BLinkDelete.before()) System.out.println("Error found in deleteFirst. Should be positioned before when empty but is not, meaning one of its references is still set");
	if(!BLinkDelete.isEmpty()) System.out.print("Error found in deleteFirst. Should be empty after deletion but is not");

	//Test with array with multiple entries
	BLinkDelete.insertFirst(7);
	BLinkDelete.insertFirst(6);
	BLinkDelete.insertFirst(5);
	BLinkDelete.insertFirst(4);
	BLinkDelete.insertFirst(3);
	BLinkDelete.insertFirst(2);
	BLinkDelete.insertFirst(1); //List is now 1, 2, 3, 4, 5, 6, 7

	//Testing if cursor is before
	BLinkDelete.goBefore();
	BLinkDelete.deleteFirst();
	if(!BLinkDelete.before()) System.out.println("Error found in deleteFirst. Cursor should not have been moved from before position but was");
	//Testing if cursor on first element. Intended design is to move onto next element, which would be the new head
	BLinkDelete.goFirst();
	BLinkDelete.deleteFirst(); //List is now 3, 4, 5, 6, 7
	if(BLinkDelete.item() != 3) System.out.println("Error found in deleteFirst. The cursor should point to the new head but does not");
	if(BLinkDelete.prevPosition != null) System.out.println("Error found in deleteFirst. The cursors previous reference is not null");
	//Testing if cursor is later in the list
	BLinkDelete.goForth();
	BLinkDelete.goForth(); //Should now be pointing to 5
	BLinkDelete.deleteFirst(); //List is now 4, 5, 6, 7
	if(BLinkDelete.item() != 5) System.out.println("Error found in deleteFirst. When cursor pointed to middle, it was incorrectly updated");
	if(BLinkDelete.prevPosition.item() != 4) System.out.println("Error found in deleteFirst. When cursor pointed to middle, prevPosition erroneously updated");
	//Testing to see that link is actually deleted
	BLinkDelete.deleteFirst(); //List should be 5, 6, 7
	if(BLinkDelete.prevPosition != null) System.out.println("Error found in deleteFirst. When cursor on second item, reference to deleted item still in prevPosition");
	if(((BilinkedNode280)BLinkDelete.position).previousNode != null) System.out.println("Error found in deleteFirst. New head still has reference to old node in previousNode");

	//Testing to see if deleteFirst can delete back to empty list
	BLinkDelete.deleteFirst();
	BLinkDelete.deleteFirst(); //List is 7
	if(BLinkDelete.head != BLinkDelete.tail) System.out.println("Error found in deleteFirst. When deleting down to one item, head and tail not same element");
	if(BLinkDelete.item() != 7) System.out.println("Error found in deleteFirst. Cursor should be bumping forwards when it's item is deleted, but is not");
	BLinkDelete.deleteFirst(); //List is now empty
	if(!BLinkDelete.isEmpty()) System.out.println("Error found in deleteFirst. Enough elements have been deleted so that list should be empty, but is not");

	//
	// TESTING deleteLast
	//
	BLinkEmpty = new BilinkedList280<>(); //Resets BLinkEmpty to be empty once again
	//This should throw an exception if the list is empty. This should be first test
	try{
		BLinkEmpty.deleteLast();
		System.out.println("Error found in deleteLast. Should have thrown error since list was empty, but did not.");
	}
	catch(Exception e){
	}

	//Test with single entry in the list. Should delete it and leave cursor in before position
	BLinkDelete.insert(25);
	if(BLinkDelete.head.item() != 25) System.out.println("Error in setup for testing. insert() must not have worked");
	BLinkDelete.deleteLast(); //Should now be empty
	if(BLinkDelete.head != null || BLinkDelete.tail != null) System.out.println("Error found in deleteLast. Head and Tail should both be null but are not");
	if(!BLinkDelete.before()) System.out.println("Error found in deleteLast. Should be positioned before when empty but is not, meaning one of its references is still set");
	if(!BLinkDelete.isEmpty()) System.out.print("Error found in deleteLast. Should be empty after deletion but is not");

	//Test with array with multiple entries
	BLinkDelete.insertFirst(7);
	BLinkDelete.insertFirst(6);
	BLinkDelete.insertFirst(5);
	BLinkDelete.insertFirst(4);
	BLinkDelete.insertFirst(3);
	BLinkDelete.insertFirst(2);
	BLinkDelete.insertFirst(1); //List is now 1, 2, 3, 4, 5, 6, 7

	//Testing if cursor is before
	BLinkDelete.goBefore();
	BLinkDelete.deleteLast(); //List is now 1, 2, 3, 4, 5, 6
	if(!BLinkDelete.before()) System.out.println("Error found in deleteLast. Cursor was before, so should still be before.");

	//Testing if cursor is after. Should update prevPosition to be the new tail
	BLinkDelete.goLast();
	BLinkDelete.deleteLast(); //List is now 1, 2, 3, 4, 5
	if(!BLinkDelete.after()) System.out.println("Error found in deleteLast. When cursor is on last element it should be moved to after");
	if(BLinkDelete.prevPosition.item() != 5) System.out.println("Error found in deleteLast. Cursor is now after but prevPosition is not the tail");

	//Testing if cursor in middle of list. Check that cursor is unchange and that tail is correct and does not link to deleted node
	BLinkDelete.goFirst();
	BLinkDelete.goForth();
	BLinkDelete.goForth(); //Cursor is now on 3rd element
	BLinkDelete.deleteLast(); //List is now 1, 2, 3, 4
	if(BLinkDelete.item() != 3 || BLinkDelete.prevPosition.item() != 2) System.out.println("Error found in deleteLast. Cursor was updated without reason");
	if(BLinkDelete.tail.item() != 4) System.out.println("Error found in deleteLast. After deletion tail is not set correctly");
	if(BLinkDelete.tail.nextNode != null) System.out.println("Error found in deleteLast, After deletions the tail should no longer reference the next node but it is not null");

	//
	// TESTING deleteItem()
	//

	BLinkDelete = new BilinkedList280<>();

	//Should throw an error if the list is empty. Test this first
	try{
		BLinkDelete.deleteItem();
		System.out.println("Error found in deleteItem. Should have thrown error when called on empty list but did not");
	}
	catch(Exception e){}

	//Set up list to use for testing
	BLinkDelete.insertFirst(7);
	BLinkDelete.insertFirst(6);
	BLinkDelete.insertFirst(5);
	BLinkDelete.insertFirst(4);
	BLinkDelete.insertFirst(3);
	BLinkDelete.insertFirst(2);
	BLinkDelete.insertFirst(1); //List is now 1, 2, 3, 4, 5, 6, 7

	//Should also throw error if the cursor is pointing before or after
	BLinkDelete.goBefore();
	try{
		BLinkDelete.deleteItem();
		System.out.println("Error found in deleteItem. Since cursor is before it does not point to an item, so an error should have been thrown");
	}
	catch(Exception e){}
	BLinkDelete.goAfter();
	try{
		BLinkDelete.deleteItem();
		System.out.println("Error found in deleteItem. Since cursor is after it does not point to an item, so an error should have been thrown");
	}
	catch(Exception e){}

	//Test for list with single entry with cursor on that item
	BLinkEmpty = new BilinkedList280<>();
	BLinkEmpty.insert(1);
	BLinkEmpty.goFirst(); //Point cursor at first item
	BLinkEmpty.deleteItem();
	//List should now be empty. Test this
	if(!BLinkEmpty.isEmpty()) System.out.println("Error found in deleteItem. Should have made list empty but did not");
	if(BLinkEmpty.head != null || BLinkEmpty.tail != null) System.out.println("Error found in deleteItem. Tail and head should both be null but at least one is not");
	if(!BLinkEmpty.before()) System.out.println("Error found in deleteItem. If list is empty the cursor must be before, but here it is not.");

	//Test for list with multiple entries with cursor on head. List is currently 1, 2, 3, 4, 5, 6, 7
	BLinkDelete.goFirst();
	BLinkDelete.deleteItem(); //List is now 2, 3, 4, 5, 6, 7
	if(BLinkDelete.item() != 2) System.out.println("Error found in deleteItem. The cursor should now point to the next item but does not.");
	if(BLinkDelete.head.item() != 2) System.out.println("Error found in deleteItem. The head was not updated correctly.");
	if(((BilinkedNode280)BLinkDelete.head).previousNode != null) System.out.println("Error found in deleteItem. The head should have null previousNode but the reference was not deleted.");

	//Test for list with multiple entries with cursor on 2nd node
	BLinkDelete.goFirst();
	BLinkDelete.goForth();
	BLinkDelete.deleteItem(); //List is now 2, 4, 5, 6, 7
	if(BLinkDelete.item() != 4) System.out.println("Error found in deleteItem. The cursor should have moved to the next item but it did not");
	if(BLinkDelete.prevPosition.item() != 2) System.out.println("Error found in deleteItem. THe cursor's previous position was not updated correctly");
	if(BLinkDelete.prevPosition.nextNode != BLinkDelete.position || BLinkDelete.prevPosition != ((BilinkedNode280)BLinkDelete.position).previousNode) System.out.println("Error found in deleteItem. The references previousNode and nextNode were not correctly updated");

	//Test for list with multiple entries with cursor on tail
	BLinkDelete.goLast();
	BLinkDelete.deleteItem(); //List is now 2, 4, 5, 6  and cursor should be after
	if(!BLinkDelete.after()) System.out.println("Error found in deleteItem. Since it was at the end, deleting this item should have moved the cursor to after the list but it did not");
	if(BLinkDelete.tail.item() != 6) System.out.println("Error found in deleteItem. Tail was not correctlt updated after being deleted");
	if(BLinkDelete.prevPosition != BLinkDelete.tail) System.out.println("Error found in deleteItem. Since the cursor is now after, the prevPosition should be the tail, but it is not");
	if(BLinkDelete.tail.nextNode != null) System.out.println("Error found in deleteItem. The reference from the new tail to the deleted node still exists");


	//
	//TESTING goBack
	//

	//Should throw an exception if already before the list since there is no way to go any further back
	BilinkedList280<Integer> BLinkBack = new BilinkedList280<>();
	BLinkBack.insert(5);
	BLinkBack.insertLast(15);
	BLinkBack.insertLast(25); //List should now be 5, 15, 25

	BLinkBack.goBefore();
	try{
		BLinkBack.goBack();
		System.out.println("Error found in goBack. When cursor is already before, it should throw an exception, but it did not");
	}
	catch(Exception e){}

	//Testing if it actually can loop back
	//In a try loop so if an access fails the whole thing does not stop running
	try{
		BLinkBack.goAfter();
		BLinkBack.goBack(); //Should now point to last item
		if(BLinkBack.item() != 25) System.out.println("Error found in goBack. The cursor should point to the final element but does not");
		BLinkBack.goBack(); //Should point to middle item
		if(BLinkBack.item() != 15) System.out.println("Error found in goBack. The cursor should point to the middle element but does not");
		if(BLinkBack.prevPosition.item() != 5) System.out.println("Error found in goBack. The prevPosition does not hold the correct item");
		BLinkBack.goBack(); //Should point to first item
		if(BLinkBack.item() != 5) System.out.println("Error found in goBack. The cursor should point to the first element but does not");
		if(BLinkBack.prevPosition != null) System.out.println("Error found in goBack. The cursor's previous position should be null when the current is the head but it was not");
		BLinkBack.goBack();	//Should now point before the list
		if(!BLinkBack.before()) System.out.println("Error in goBack. Should have moved back to before the list but is incorrectly not considered before");
	}
	catch(Exception e){
		System.out.println("Error in goBack. Tried to goBack when current node was already null");
	}

	//
	//TESTING goLast
	//

	//Should throw exception if the LinkedList is empty, as there is no Last element to go to
	BLinkEmpty = new BilinkedList280<>();
	try{
		BLinkEmpty.goLast();
		System.out.println("Error foudn in goLast. When called on an empty list it did not throw an exception");
	}
	catch(ContainerEmpty280Exception e){}

	//Testing on same list as in goBack. Contains 5, 15, 25
	//In a try loop incase it gets a bad reference. This should not happen
	try{
		BLinkBack.goLast();
		if(BLinkBack.item() != 25) System.out.println("Error found in goLast. Should be on the final element, but is not");
		if(BLinkBack.position != BLinkBack.tail) System.out.println("Error found in goLast. The object is not the same as the tail");
		if(BLinkBack.prevPosition.item() != 15) System.out.println("Error found in goLast. prevPosition is not pointed at the second last element");
	}
	catch(Exception e){
		System.out.println("Error in testing for goLast. Threw an exception when list was not empty");
	}

	//TESTING DONE
	}
}