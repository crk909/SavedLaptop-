//Corbin Knipfel, 11232884, crk909

package lib280.tree;

import lib280.base.CursorPosition280;
import lib280.base.Keyed280;
import lib280.base.Pair280;
import lib280.dictionary.KeyedDict280;
import lib280.exception.*;

import java.awt.image.ImagingOpException;
import java.util.concurrent.ExecutionException;

public class IterableTwoThreeTree280<K extends Comparable<? super K>, I extends Keyed280<K>> extends TwoThreeTree280<K, I> implements KeyedDict280<K,I> {

	// References to the leaf nodes with the smallest and largest keys.
	LinkedLeafTwoThreeNode280<K,I> smallest, largest;

	// These next two variables represent the cursor which
	// the methods inherited from KeyedLinearIterator280 will
	// manipulate.  The cursor may only be positioned at leaf
	// nodes, never at internal nodes.

	// Reference to the leaf node at which the cursor is positioned.
	LinkedLeafTwoThreeNode280<K,I> cursor;

	// Reference to the predecessor of the node referred to by 'cursor'
	// (or null if no such node exists).
	LinkedLeafTwoThreeNode280<K,I> prev;


	protected LinkedLeafTwoThreeNode280<K,I> createNewLeafNode(I newItem) {
		return new LinkedLeafTwoThreeNode280<K,I>(newItem);
	}


	@Override
	public void insert(I newItem) {

		if( this.has(newItem.key()) )
			throw new DuplicateItems280Exception("Key already exists in the tree.");

		// If the tree is empty, just make a leaf node.
		if( this.isEmpty() ) {
			this.rootNode = createNewLeafNode(newItem);
			// Set the smallest and largest nodes to be the one leaf node in the tree.
			this.smallest = (LinkedLeafTwoThreeNode280<K, I>) this.rootNode;
			this.largest = (LinkedLeafTwoThreeNode280<K, I>) this.rootNode;
		}
		// If the tree has one node, make an internal node, and make it the parent
		// of both the existing leaf node and the new leaf node.
		else if( !this.rootNode.isInternal() ) {
			LinkedLeafTwoThreeNode280<K,I> newLeaf = createNewLeafNode(newItem);
			LinkedLeafTwoThreeNode280<K,I> oldRoot = (LinkedLeafTwoThreeNode280<K,I>)rootNode;
			InternalTwoThreeNode280<K,I> newRoot;
			if( newItem.key().compareTo(oldRoot.getKey1()) < 0) {
				// New item's key is smaller than the existing item's key...
				newRoot = createNewInternalNode(newLeaf, oldRoot.getKey1(), oldRoot, null, null);
				newLeaf.setNext(oldRoot);
				oldRoot.setPrev(newLeaf);

				// There was one leaf node, now there's two.  Update smallest and largest nodes.
				this.smallest = newLeaf;
				this.largest = oldRoot;
			}
			else {
				// New item's key is larger than the existing item's key.
				newRoot = createNewInternalNode(oldRoot, newItem.key(), newLeaf, null, null);
				oldRoot.setNext(newLeaf);
				newLeaf.setPrev(oldRoot);

				// There was one leaf node, now there's two.  Update smallest and largest nodes.
				this.smallest = oldRoot;
				this.largest = newLeaf;
			}
			this.rootNode = newRoot;
		}
		else {
			Pair280<TwoThreeNode280<K,I>, K> extra = this.insert((InternalTwoThreeNode280<K,I>)this.rootNode, newItem);

			// If extra returns non-null, then the root was split and we need
			// to make a new root.
			if( extra != null ) {
				InternalTwoThreeNode280<K,I> oldRoot = (InternalTwoThreeNode280<K,I>)rootNode;

				// extra always contains larger keys than its sibling.
				this.rootNode = createNewInternalNode(oldRoot, extra.secondItem(), extra.firstItem(), null, null);
			}
		}
	}


	/**
	 * Recursive helper for the public insert() method.
	 * @param root Root of the (sub)tree into which we are inserting.
	 * @param newItem The item to be inserted.
	 */
	protected Pair280<TwoThreeNode280<K,I>, K> insert(TwoThreeNode280<K,I> root,
                                                      I newItem) {

		if( !root.isInternal() ) {
			// If root is a leaf node, then it's time to create a new
			// leaf node for our new element and return it so it gets linked
			// into root's parent.
			Pair280<TwoThreeNode280<K,I>, K> extraNode;
			LinkedLeafTwoThreeNode280<K,I> oldLeaf = (LinkedLeafTwoThreeNode280<K, I>) root;

			// If the new element is smaller than root, copy root's element to
			// a new leaf node, put new element in existing leaf node, and
			// return new leaf node.
			if( newItem.key().compareTo(root.getKey1()) < 0) {
				extraNode = new Pair280<TwoThreeNode280<K,I>, K>(createNewLeafNode(root.getData()), root.getKey1());
				((LeafTwoThreeNode280<K,I>)root).setData(newItem);
			}
			else {
				// Otherwise, just put the new element in a new leaf node
				// and return it.
				extraNode = new Pair280<TwoThreeNode280<K,I>, K>(createNewLeafNode(newItem), newItem.key());
			}

			LinkedLeafTwoThreeNode280<K,I> newLeaf= (LinkedLeafTwoThreeNode280<K, I>) extraNode.firstItem();

			// No matter what happens above, the node 'newLeaf' is a new leaf node that is
			// immediately to the right of the node 'oldLeaf'.


			// TODO Link newLeaf to its proper successor/predecessor nodes and
			//  adjust links of successor/predecessor nodes accordingly.

			//If there was a node right of oldLeaf, update it
			if(oldLeaf.next() != null){
				oldLeaf.next().setPrev(newLeaf);
			}

			//Update rest of references
			newLeaf.setNext(oldLeaf.next());
			newLeaf.setPrev(oldLeaf);
			oldLeaf.setNext(newLeaf);

			// TODO Adjust largest if necessary

			//If there is not a node to the right of the newLeaf, then it must be the largest item
			if(newLeaf.next() == null){
				this.largest = newLeaf;
			}

			// (this.smallest will never need adjustment because if a new
			//  smallest element is inserted, it gets put in the existing
			//  leaf node, and the old smallest element is copied to a
			//  new node -- this is "true" case for the previous if/else.)


			return extraNode;
		}
		else { // Otherwise, recurse!
			Pair280<TwoThreeNode280<K,I>, K> extra;
			TwoThreeNode280<K,I> insertSubtree;

			if( newItem.key().compareTo(root.getKey1()) < 0 ) {
				// decide to recurse left
				insertSubtree = root.getLeftSubtree();
			}
			else if(!root.isRightChild() || newItem.key().compareTo(root.getKey2()) < 0 ) {
				// decide to recurse middle
				insertSubtree = root.getMiddleSubtree();
			}
			else {
				// decide to recurse right
				insertSubtree = root.getRightSubtree();
			}

			// Actually recurse where we decided to go.
			extra = insert(insertSubtree, newItem);

			// If recursion resulted in a new node needs to be linked in as a child
			// of root ...
			if( extra != null ) {
				// Otherwise, extra.firstItem() is an internal node...
				if( !root.isRightChild() ) {
					// if root has only two children.
					if( insertSubtree == root.getLeftSubtree() ) {
						// if we inserted in the left subtree...
						root.setRightSubtree(root.getMiddleSubtree());
						root.setMiddleSubtree(extra.firstItem());
						root.setKey2(root.getKey1());
						root.setKey1(extra.secondItem());
						return null;
					}
					else {
						// if we inserted in the right subtree...
						root.setRightSubtree(extra.firstItem());
						root.setKey2(extra.secondItem());
						return null;
					}
				}
				else {
					// otherwise root has three children
					TwoThreeNode280<K, I> extraNode;
					if( insertSubtree == root.getLeftSubtree()) {
						// if we inserted in the left subtree
						extraNode = createNewInternalNode(root.getMiddleSubtree(), root.getKey2(), root.getRightSubtree(), null, null);
						root.setMiddleSubtree(extra.firstItem());
						root.setRightSubtree(null);
						K k1 = root.getKey1();
						root.setKey1(extra.secondItem());
						return new Pair280<TwoThreeNode280<K,I>, K>(extraNode, k1);
					}
					else if( insertSubtree == root.getMiddleSubtree()) {
						// if we inserted in the middle subtree
						extraNode = createNewInternalNode(extra.firstItem(), root.getKey2(), root.getRightSubtree(), null, null);
						root.setKey2(null);
						root.setRightSubtree(null);
						return new Pair280<TwoThreeNode280<K,I>, K>(extraNode, extra.secondItem());
					}
					else {
						// we inserted in the right subtree
						extraNode = createNewInternalNode(root.getRightSubtree(), extra.secondItem(), extra.firstItem(), null, null);
						K k2 = root.getKey2();
						root.setKey2(null);
						root.setRightSubtree(null);
						return new Pair280<TwoThreeNode280<K,I>, K>(extraNode, k2);
					}
				}
			}
			// Otherwise no new node was returned, so there is nothing extra to link in.
			else return null;
		}
	}


	@Override
	public void delete(K keyToDelete) {
		if( this.isEmpty() ) return;

		if( !this.rootNode.isInternal()) {
			if( this.rootNode.getKey1() == keyToDelete ) {
				this.rootNode = null;
				this.smallest = null;
				this.largest = null;
			}
		}
		else {
			delete(this.rootNode, keyToDelete);
			// If the root only has one child, replace the root with its
			// child.
			if( this.rootNode.getMiddleSubtree() == null) {
				this.rootNode = this.rootNode.getLeftSubtree();
				if( !this.rootNode.isInternal() ) {
					this.smallest = (LinkedLeafTwoThreeNode280<K, I>) this.rootNode;
					this.largest = (LinkedLeafTwoThreeNode280<K, I>) this.rootNode;
				}
			}
		}
	}


	/**
	 * Given a key, delete the corresponding key-item pair from the tree.
	 * @param root root of the current tree
	 * @param keyToDelete The key to be deleted, if it exists.
	 */
	protected void delete(TwoThreeNode280<K, I> root, K keyToDelete ) {
		if( root.getLeftSubtree().isInternal() ) {
			// root is internal, so recurse.
			TwoThreeNode280<K,I> deletionSubtree;
			if( keyToDelete.compareTo(root.getKey1()) < 0){
				// recurse left
				deletionSubtree = root.getLeftSubtree();
			}
			else if( root.getRightSubtree() == null || keyToDelete.compareTo(root.getKey2()) < 0 ){
				// recurse middle
				deletionSubtree = root.getMiddleSubtree();
			}
			else {
				// recurse right
				deletionSubtree = root.getRightSubtree();
			}

			delete(deletionSubtree, keyToDelete);

			// Do the first possible of:
			// steal left, steal right, merge left, merge right
			if( deletionSubtree.getMiddleSubtree() == null)
				if(!stealLeft(root, deletionSubtree))
					if(!stealRight(root, deletionSubtree))
						if(!giveLeft(root, deletionSubtree))
							if(!giveRight(root, deletionSubtree))
								throw new InvalidState280Exception("This should never happen!");

		}
		else {
			// children of root are leaf nodes
			if( root.getLeftSubtree().getKey1().compareTo(keyToDelete) == 0 ) {
				// leaf to delete is on left

				// TODO Unlink leaf from it's linear successor/predecessor
				//  Hint: Be prepared to typecast where appropriate.

				//Get references to the items needed
				LinkedLeafTwoThreeNode280<K,I> toDelete = (LinkedLeafTwoThreeNode280)root.getLeftSubtree();
				LinkedLeafTwoThreeNode280<K,I> leftItem = toDelete.prev();
				LinkedLeafTwoThreeNode280<K,I> rightItem = toDelete.next();

				//Delete the references to the node
				toDelete.setPrev(null);
				toDelete.setNext(null);

				//Set the left and right to point to each other
				if(leftItem != null) leftItem.setNext(rightItem);
				if(rightItem != null) rightItem.setPrev(leftItem);

				//Update smallest/largest
				if(leftItem == null)this.smallest = rightItem;
				if(rightItem == null)this.largest = leftItem;




				// Proceed with deletion of leaf from the 2-3 tree.
				root.setLeftSubtree(root.getMiddleSubtree());
				root.setMiddleSubtree(root.getRightSubtree());
				if(root.getMiddleSubtree() == null)
					root.setKey1(null);
				else
					root.setKey1(root.getKey2());
				if( root.getRightSubtree() != null) root.setKey2(null);
				root.setRightSubtree(null);
			}
			else if( root.getMiddleSubtree().getKey1().compareTo(keyToDelete) == 0 ) {
				// leaf to delete is in middle

				// TODO Unlink leaf from it's linear successor/predecessor
				//  Hint: Be prepared to typecast where appropriate.

				//Get references to the items needed
				LinkedLeafTwoThreeNode280<K,I> toDelete = (LinkedLeafTwoThreeNode280)root.getMiddleSubtree();
				LinkedLeafTwoThreeNode280<K,I> leftItem = toDelete.prev();
				LinkedLeafTwoThreeNode280<K,I> rightItem = toDelete.next();

				//Delete the references to the node
				toDelete.setPrev(null);
				toDelete.setNext(null);

				//Set the left and right to point to each other
				if(leftItem != null) leftItem.setNext(rightItem);
				if(rightItem != null) rightItem.setPrev(leftItem);

				//Update smallest/largest
				if(leftItem == null)this.smallest = rightItem;
				if(rightItem == null)this.largest = leftItem;




				// Proceed with deletion from the 2-3 tree.
				root.setMiddleSubtree(root.getRightSubtree());
				if(root.getMiddleSubtree() == null)
					root.setKey1(null);
				else
					root.setKey1(root.getKey2());

				if( root.getRightSubtree() != null) {
					root.setKey2(null);
					root.setRightSubtree(null);
				}
			}
			else if( root.getRightSubtree() != null && root.getRightSubtree().getKey1().compareTo(keyToDelete) == 0 ) {
				// leaf to delete is on the right

				// TODO Unlink leaf from it's linear successor/predecessor
				//  Hint: Be prepared to typecast where appropriate.


				//Get references to the items needed
				LinkedLeafTwoThreeNode280<K,I> toDelete = (LinkedLeafTwoThreeNode280)root.getRightSubtree();
				LinkedLeafTwoThreeNode280<K,I> leftItem = toDelete.prev();
				LinkedLeafTwoThreeNode280<K,I> rightItem = toDelete.next();

				//Delete the references to the node
				toDelete.setPrev(null);
				toDelete.setNext(null);

				//Set the left and right to point to each other
				if(leftItem != null) leftItem.setNext(rightItem);
				if(rightItem != null) rightItem.setPrev(leftItem);

				//Update smallest/largest
				if(leftItem == null)this.smallest = rightItem;
				if(rightItem == null)this.largest = leftItem;




				// Proceed with deletion of the node from the 2-3 tree.
				root.setKey2(null);
				root.setRightSubtree(null);
			}
			else {
				// key to delete does not exist in tree.
			}
		}
	}


	@Override
	public K itemKey() throws NoCurrentItem280Exception {
		//TODO no im done
		if(!this.itemExists()) throw new NoCurrentItem280Exception("Cursor not pointing to an item, so no key found");
		return this.cursor.data.key();
	}


	@Override
	public Pair280<K, I> keyItemPair() throws NoCurrentItem280Exception {
		// Return a pair consisting of the key of the item
		// at which the cursor is positioned, and the entire
		// item in the node at which the cursor is positioned.
		if( !itemExists() )
			throw new NoCurrentItem280Exception("There is no current item from which to obtain its key.");
		return new Pair280<K, I>(this.itemKey(), this.item());
	}


	@Override
	public I item() throws NoCurrentItem280Exception {
		if (!this.itemExists()) throw new NoCurrentItem280Exception("There is no item positioned at the cursor");
		return this.cursor.data;
	}


	@Override
	public boolean itemExists() {
		return this.cursor != null;
	}


	@Override
	public boolean before() {
		return this.cursor == null && this.prev == null;
	}


	@Override
	public boolean after() {
		return this.cursor == null && this.prev != null || this.isEmpty();
	}


	@Override
	public void goForth() throws AfterTheEnd280Exception {
		if( this.after() ) throw new AfterTheEnd280Exception("Cannot advance the cursor past the end.");
		if( this.before() ) this.goFirst();
		else {
			this.prev = this.cursor;
			this.cursor = this.cursor.next();
		}
	}


	@Override
	public void goFirst() throws ContainerEmpty280Exception {
		if(this.isEmpty()) throw new ContainerEmpty280Exception("Attempted to move linear iterator to first element of an empty tree.");
		this.prev = null;
		this.cursor = this.smallest;
	}


	@Override
	public void goBefore() {
		this.prev = null;
		this.cursor = null;
	}


	@Override
	public void goAfter() {
		this.prev = this.largest;
		this.cursor = null;
	}


	@Override
	public CursorPosition280 currentPosition() {
		return new TwoThreeTreePosition280<K,I>(this.cursor, this.prev);
	}


	@SuppressWarnings("unchecked")
	@Override
	public void goPosition(CursorPosition280 c) {
		if(c instanceof TwoThreeTreePosition280 ) {
			this.cursor = ((TwoThreeTreePosition280<K,I>) c).cursor;
			this.prev = ((TwoThreeTreePosition280<K,I>) c).prev;
		}
		else {
			throw new InvalidArgument280Exception("The provided position was not a TwoThreeTreePosition280 object.");
		}
	}


	public void search(K k) {
		// TODO Position the cursor at the item with key k (if such an item exists).
		//  Don't use the cursor for this -- this will cause the search to be O(n).
		//  Instead, Use the inherited protected find() method to locate the node containing k if it exists,
		//  then adjust the cursor variables to refer to it.  find() is O(log n).
		//  If no item with key k can be found leave the cursor in the after position.
		cursor = (LinkedLeafTwoThreeNode280<K, I>)find(this.rootNode,k);
	}


	@Override
	public void searchCeilingOf(K k) {
		// Position the cursor at the smallest item that
		// has key at least as large as 'k', if such an
		// item exists.  If no such item exists, leave
		// the cursor in the after position.

		// This one is easier to do with a linear search.
		// Could make it potentially faster but the solution is
		// not obvious -- just use linear search via the cursor.

		// If it's empty, do nothing; itemExists() will be false.
		if( this.isEmpty() )
			return;

		// Find first item item >= k.  If there is no such item,
		// cursor will end up in after position, and that's fine
		// since itemExists() will be false.
		this.goFirst();
		while(this.itemExists() && this.itemKey().compareTo(k) < 0) {
			this.goForth();
		}

	}

	@Override
	public void setItem(I x) throws NoCurrentItem280Exception,
            InvalidArgument280Exception {
		// TODO Store the item x in the node at which the cursor is positioned *if* the item in that node's key
		//   matches the key of x. Otherwise throw an exception indicating that the item in the node can't be replaced
		//   becuase it's key does not match the key of x.

		if(!itemExists()) throw new NoCurrentItem280Exception("Not currently pointing to an item so cannot set it");
		if(this.itemKey().compareTo(x.key()) != 0) throw new InvalidArgument280Exception("Key of given item does not match key of item at cursor, so cannot replace it.");
		this.cursor.setData(x);

	}


	@Override
	public void deleteItem() throws NoCurrentItem280Exception {
		// TODO Remove the item at which the cursor is positioned from the tree.
		// Leave the cursor on the successor of the deleted item.
		if(!this.itemExists()) throw new NoCurrentItem280Exception("Not pointing to an item, so cannot delete the current item");
		K toDelete = this.itemKey();
		this.goForth();
		delete(toDelete);
		// Hint: If this takes more than 5 or 6 lines, you're doing it wrong!
	}





    @Override
    public String toStringByLevel() {
        String s = super.toStringByLevel();

        s += "\nThe Linear Ordering is: ";
        CursorPosition280 savedPos = this.currentPosition();
        this.goFirst();
        while(this.itemExists()) {
            s += this.itemKey() + ", ";
            this.goForth();
        }
        this.goPosition(savedPos);

        if( smallest != null)
            s += "\nSmallest: " + this.smallest.getKey1();
        if( largest != null ) {
            s += "\nLargest: " + this.largest.getKey1();
        }
        return s;
    }

	public static void main(String args[]) {

		// A class for an item that is compatible with our 2-3 Tree class.  It has to implement Keyed280
		// as required by the class header of the 2-3 tree.  Keyed280 just requires that the item have a method
		// called key() that returns its key.  You *must* test your tree using Loot objects.

		class Loot implements Keyed280<String> {
			protected int goldValue;
			protected String key;

			@Override
			public String key() {
				return key;
			}

			@SuppressWarnings("unused")
			public int itemValue() {
				return this.goldValue;
			}

			Loot(String key, int i) {
				this.goldValue = i;
				this.key = key;
			}

		}

		// Create a tree to test with.
		IterableTwoThreeTree280<String, Loot> T =
				new IterableTwoThreeTree280<String, Loot>();

		// An example of instantiating an item. (you can remove this if you wish)
		Loot sampleItem = new Loot("Magic Armor", 1000);

		// Insert your first item! (you can remove this if you wish)
		T.insert(sampleItem);

		// TODO Write your regression test here

		//Add items to make initial tree
		Loot IceSword = new Loot("Ice Sword", 311);
		Loot FireSword = new Loot("Fire Sword", 255);
		Loot CoolHelmet = new Loot("Cool Helmet", 2000);
		Loot BobsBrain = new Loot("Bob's Rotten Brain", 1);

		T.insert(IceSword);
		T.insert(FireSword);
		T.insert(CoolHelmet);
		T.insert(BobsBrain);

		//Also create an empty tree for testing edge cases
		IterableTwoThreeTree280<String, Loot> EmptyLoot = new IterableTwoThreeTree280<>();

		//   TESTING FOR ITERATION AND CURSOR POSITION FUNCTIONS

		//Testing goBefore. Should be before(), should not be after
		T.goBefore();
		if(!T.before()) System.out.println("Error found in goBefore(). Cursor was not placed to before()");
		if(T.after()) System.out.println("Error found in goBefore(). Cursor reports as after incorrectly");
		if(T.itemExists()) System.out.println("Error found in itemExists(). Item should not exist but it does");

		//Testing goAfter.
		T.goAfter();
		if(T.before()) System.out.println("Error found in goAfter(). Cursor was not placed to after position.");
		if(!T.after()) System.out.println("Error found in goAfter(). Cursor should be after");
		if(T.itemExists()) System.out.println("Error found in itemExists. Cursor is after but returned true");

		//Testing goFirst.
		T.goFirst();
		if(T.before()) System.out.println("Error found in goFirst(). Cursor still reports as before.");
		if(T.after()) System.out.println("Error found in goFirst(). Cursor still reports as after");
		if(!T.itemExists()) System.out.println("Error found in itemExists(). Item does exist but reported hat it does not.");
		if(T.item().key() != BobsBrain.key()) System.out.println("Error found in goFirst(). Incorrect item was returned after calling.");

		//Causing goFirst to throw error
		try{
			EmptyLoot.goFirst();
			System.out.println("Error in goFirst(). Should throw error when used on empty tree, but did not.");
		}
		catch(ContainerEmpty280Exception e){}

		//Testing goForth
		T.goBefore();
		try{
			T.goForth();
		}
		catch(AfterTheEnd280Exception e){
			System.out.println("Error found in goForth(). Threw error when called on tree with cursor in before position when it should not.");
		}
		T.goForth();
		if(!T.itemExists()) System.out.println("Error found in goForth(). Item should still exist, but does not");
		if(T.item().key() != CoolHelmet.key()) System.out.println("Error found in goForth(). Item does not match expected after calling.");
		T.goForth();
		T.goForth();
		T.goForth();
		if(!T.itemExists()) System.out.println("Error found in goForth(). Item should still exist, but does not");
		if(T.item().key() != sampleItem.key()) System.out.println("Error found in goForth(). Item does not match expected after calling.");
		T.goForth(); //This should move to after
		if(T.itemExists()) System.out.println("Error found in goForth(). Should have moved to after the tree, but did not.");
		if(!T.after()) System.out.println("Error found in goForth(). Should be after but is not.");

		//Trying to goForth already after end
		try{
			T.goForth();
			System.out.println("Error found in goForth(). Should throw error when being called when already after, but did not.");
		}
		catch(AfterTheEnd280Exception e){}

		//Causing goForth to throw error
		try{
			EmptyLoot.goForth();
			System.out.println("Error found in goForth(). Trying to goForth on an empty tree should throw error.");
		}
		catch(AfterTheEnd280Exception e){}

		//Testing currentPosition
		T.goFirst();
		CursorPosition280 temp = T.currentPosition();
		if(((TwoThreeTreePosition280)temp).cursor.data.key() != BobsBrain.key()) System.out.println("Error in currentPosition(). cursor does not hold correct data");
		if(((TwoThreeTreePosition280)temp).prev != null) System.out.println("Error found in currentPosition(). prev attribute should be null but is not.");

		T.goForth();
		temp = T.currentPosition();
		if(((TwoThreeTreePosition280)temp).cursor.data.key() != CoolHelmet.key()) System.out.println("Error found in currentPosition(). Cursor does not hold correct item.");
		if(((TwoThreeTreePosition280)temp).prev.data.key() != BobsBrain.key()) System.out.println("Error found in currectPosition(). prev attribute does not hold correct data.");

		//Testing goPosition
		T.goFirst();
		T.goForth();
		temp = T.currentPosition();
		T.goAfter();
		T.goPosition(temp);
		if(!T.itemExists()) System.out.println("Error founn in goPosition. After calling with position on second element, not pointing to item.");
		if(T.item().key() != CoolHelmet.key()) System.out.println("Error found in goPosition. Did not point to correct item.");


		//Testing search
		T.search("Fire Sword");
		if(!T.itemExists()) {
			System.out.println("Error found in search(). After search cursor not pointing to item.");
			if (T.item().key() != FireSword.key()) System.out.println("Error found in search(). Item pointed to does not have key searched for");
		}
		//Search for item not in tree
		T.search("No key");
		if(T.itemExists()) System.out.println("Error found in search(). After search for non-existing item cursor still points to item.");

		//Search on empty tree
		try{
			EmptyLoot.search("Nothing");
		}
		catch(Exception e){
			System.out.println("Search on empty tree threw error when it should not: " + e);
		}

		//Testing searchCeilingOf
		T.searchCeilingOf("AAA"); //Should get first, Bobs Brain
		if(!T.itemExists()) System.out.println("Error found in searchCeilingOf(). Does not point to an item when it should.");
		if(T.item().key() != BobsBrain.key()) System.out.println("Error found in searchCeilingOf(). Does not point to correct item.");

		T.searchCeilingOf("ZZZ");
		if(!T.after()) System.out.println("Error found in searchCeilingOf(). No key is greater than ZZZ so should point to after.");

		T.searchCeilingOf(FireSword.key());
		if(!T.itemExists()) System.out.println("Error found in searchCeilingOf(). Should point to an item after search of a key in middle of tree but does not.");
		if(T.item().key() != FireSword.key()) System.out.println("Error found in searchCeilingOf(). Should point to the item with the given key.");

		//Testing getters. item(), itemKey(), keyItemPair()
		T.goFirst();
		T.goForth(); //Pointing to Cool Helmet
		if(T.item() != CoolHelmet) System.out.println("Error found in item(). Item does not match expected result.");
		if(T.itemKey() != CoolHelmet.key()) System.out.println("Error found in itemKey(). Key does not match expected result.");
		Pair280<String, Loot> testPair = T.keyItemPair();
		if(testPair.firstItem() != CoolHelmet.key()) System.out.println("Error found in keyItemPair(). First item of pair does not match key of item.");
		if(testPair.secondItem() != CoolHelmet) System.out.println("Error found in keyItemPair(). Second item of pair does not match the expected item.");

		//Testing getters when not pointing to item
		T.goBefore();

		//Testing item() when !itemExists()
		try{
			T.item();
			System.out.println("Error found in item(). Should throw error when cursor not pointing to item but did not.");
		}
		catch(NoCurrentItem280Exception e){}

		//Testing itemKey() when !itemExists()
		try{
			T.itemKey();
			System.out.println("Error found in itemKey(). Should throw error when cursor not pointing to item but did not.");
		}
		catch(NoCurrentItem280Exception e){}

		//Testing keyItemPair() when !itemExists()
		try{
			T.keyItemPair();
			System.out.println("Error found in keyItemPair(). Should throw error when cursor not pointing to item but did not.");
		}
		catch(NoCurrentItem280Exception e){}

		//Testing setItem()
		T.goFirst();
		Loot Replacement = new Loot("Bob's Rotten Brain", 1111);
		try{
			T.setItem(Replacement);
		}
		catch(NoCurrentItem280Exception e){
			System.out.println("Error found in setItem(). Throws NoItem error when item exists.");
		}
		catch(InvalidArgument280Exception e){
			System.out.println("Error found in setItem(). Threw error for keys not matching when they should match.");
		}
		if(T.item().goldValue != 1111) System.out.println("Error found in setItem(). Item was not updated correctly after being called.");

		//Testing setItem when not pointing to an item
		T.goBefore();
		try{
			T.setItem(Replacement);
			System.out.println("Error found in setItem(). Called when not pointing to any item but did not throw any exception.");
		}
		catch(NoCurrentItem280Exception e){}

		//Testing setItem when keys do not match
		Loot BadReplacement = new Loot("No Match", 222);
		T.goFirst();
		try{
			T.setItem(BadReplacement);
			System.out.println("Error found in setItem(). Did not throw an error despite the keys not matching for given and cursor.");
		}
		catch(InvalidArgument280Exception e){}

		//Testing delete

		//Delete middle item and confirm state of tree
		T.delete(FireSword.key());
		T.search(FireSword.key());
		if(T.itemExists()) System.out.println("Error found in delete(). Item still was present in the tree afterwards.");
		if(T.smallest.data.key() != BobsBrain.key()) System.out.println("Error found in delete(). After deletion of middle item smallest attribute is incorrect.");
		if(T.largest.data.key() != sampleItem.key()) System.out.println("Error found in delete(). After deletion of middle item largest attribute is incorrect.");

		//Loop through leaf nodes using next attribute, making sure it does not include deleted item
		T.goFirst();
		LinkedLeafTwoThreeNode280 testNode = T.cursor;
		while(testNode != null){
			if(testNode.data.key() == FireSword.key()) System.out.println("Error found in delete(). After deletion of middle item, it was still linked to other leaf nodes.");
			testNode = testNode.next();
		}

		//Loop through leaf nodes using after attribute, making sure it does not include deleted item
		T.search(sampleItem.key());
		testNode = T.cursor;
		while(testNode != null){
			if(testNode.data.key() == FireSword.key()) System.out.println("Error found in delete(). After deletion of middle item, it was still linked to other leaf nodes.");
			testNode = testNode.prev();
		}

		//Delete first item
		T.delete(BobsBrain.key());
		T.search(BobsBrain.key());
		if(T.itemExists()) System.out.println("Error found in delete(). Did not successfully delete first item");
		if(T.smallest.data.key() != CoolHelmet.key()) System.out.println("Error found in delete(). Deleting smallest item should have updated smallest but did not do so correctly.");

		//Only need to loop through using prev, since if it was not smallest, it will not be linked to with next
		T.search(sampleItem.key());
		testNode = T.cursor;
		while(testNode != null){
			if(testNode.data.key() == BobsBrain.key()) System.out.println("Error found in delete(). After deletion of first item, it was still linked to other leaf nodes.");
			testNode = testNode.prev();
		}

		//Deleting largest item in the list
		T.delete(sampleItem.key());
		T.search(sampleItem.key());
		if(T.itemExists()) System.out.println("Error found in delete(). After deletion of last item, it is still found in the tree.");
		if(T.smallest.data.key() != CoolHelmet.key()) System.out.println("Error found in delete(). After deletion of last item, smallest attribute set incorrectly.");
		if(T.largest.data.key() != IceSword.key()) System.out.println("Error found in delete(). After deletion og last item, largest attribute was not updated correctly.");

		//Loop through next attributes ensuring it is not present
		T.goFirst();
		testNode = T.cursor;
		while(testNode != null){
			if(testNode.data.key() == sampleItem.key()) System.out.println("Error found in delete(). After deletion of Last item, it was still linked to other leaf nodes.");
			testNode = testNode.next();
		}

		//Testing deleteItem()
		T.search(IceSword.key());
		if(T.itemExists()) T.deleteItem();
		T.search(IceSword.key());
		if(T.itemExists()) System.out.println("Error found in deleteItem(). The item pointed to was not deleted.");

		//Only 1 item should remain, so testing is easier now
		//Errors here would be deletes fault, since actual deletion is done by that function
		if(T.smallest.data.key() != CoolHelmet.key()) System.out.println("Error found in delete(). After deletion with 2 items, smallest is set incorrectly.");
		if(T.largest.data.key() != CoolHelmet.key()) System.out.println("Error found in delete(). After deletion with 2 items, largest is set incorrectly.");
		T.goFirst();
		if(T.cursor.next() != null || T.cursor.prev() != null) System.out.println("Error found in delete(). After deletion with 2 items, items next or prev attribute is incorrectly not null.");

		//Testing deleteItem() when not pointing to item
		T.goBefore();
		try{
			T.deleteItem();
			System.out.println("Error found in deleteItem(). When called with !itemExists, did not throw error.");
		}
		catch(NoCurrentItem280Exception e){}

		//Testing delete on tree with 1 element
		T.delete(CoolHelmet.key());
		T.search(CoolHelmet.key());
		if(T.itemExists()) System.out.println("Error found in delete(). When called on tree with 1 item, search still finds it.");
		if(T.smallest != null || T.largest != null) System.out.println("Error found in delete(). When called on 1 item tree, smallest and largest are not null.");
		if(!T.isEmpty()) System.out.println("Error found in delete(). After deletion on tree with 1 item, T is not empty.");

		//End of Testing
	}

}
