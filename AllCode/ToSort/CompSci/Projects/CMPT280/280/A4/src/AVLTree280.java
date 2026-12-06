//Corbin Knipfel, 11232884, crk909

import lib280.base.Dispenser280;
import lib280.base.Searchable280;
import lib280.exception.ContainerEmpty280Exception;
import lib280.exception.DuplicateItems280Exception;
import lib280.exception.InvalidState280Exception;
import lib280.exception.NoCurrentItem280Exception;
import lib280.tree.SimpleTree280;

import javax.swing.plaf.basic.BasicInternalFrameTitlePane;


public class AVLTree280<I extends Comparable<? super I>> implements Searchable280<I>, Dispenser280<I>, SimpleTree280<I> {

    /**
     * Node that is the root of the tree
     */
    protected AVLNode<I> rootNode;

    /**
     * Cursor used for internal functions
     */
    protected AVLNode<I> cursor;

    /**
     * Parent node of the node pointed to by the cursor
     */
    protected AVLNode<I> parent;

    /**
     * Boolean used for recursion to keep track of which side of the parent the cursor is on
     */
    boolean isLeft;

    /**
     * Boolean for whether or not searches should be restarted
     * This should only be false in special cases
     */
    protected boolean searchRestart;

    /**
     * Constructor for AVLTree
     */
    public AVLTree280() {
        rootNode = null;
        cursor = null;
        parent = null;
        searchRestart = true;
    }

    /**
     * Create a new AVLNode containing the specified item
     * @param item The item to be contained in the new node
     * @return AVLNode of type I containing x as the item
     */
    private AVLNode<I> createNewNode(I item) {
        return new AVLNode<I>(item);
    }

    /**
     * Inserts the item at the appropriate spot using recursion
     * @param x item to be inserted into the data structure
     */
    private void doInsert(I x){
        //If the tree is empty, insert it at the root
        if (this.isEmpty()) {
            rootNode = createNewNode(x);
        }
        //If the item to be inserted is bigger than the current node recursively call to the right
        else if (x.compareTo(rootItem()) > 0) {
            AVLTree280<I> rightTree = rootRightSubtree();
            rightTree.insert(x);
            this.rootNode.setRightNode(rightTree.rootNode);
        }
        //If the item to be inserted is smaller than the current node recursively call to the left
        else {
            AVLTree280<I> leftTree = rootLeftSubtree();
            leftTree.insert(x);
            this.rootNode.setLeftNode(leftTree.rootNode);
        }
        //Ensure balance maintained
        if (this.checkHeight()) {
            //Since this will check from the bottom up, the node this returns true on will be the critical node if an imbalance is present
            this.balance();
        }
    }

    /**
     * Calls for the item given to be inserted into the AVLTree
     * Preconditions: Item to be inserted must not already exist in the tree
     *
     * @param x item to be inserted into the data structure
     */
    @Override
    public void insert(I x) throws DuplicateItems280Exception{
        if(this.has(x)) throw new DuplicateItems280Exception("The item to be inserted is already present in the AVLTree.");
        doInsert(x);
    }

    /**
     * Updates the height of the node and checks if it is a critical node
     * @return true if an imbalance of 2 or more is found, false otherwise
     */
    private boolean checkHeight() throws ContainerEmpty280Exception {
        if (this.isEmpty())
            //If the tree is empty there are no heights to update, so there is no imbalance
            return false;

        if (rootLeftSubtree().isEmpty()) rootNode.leftHeight = 0;
        else rootNode.leftHeight = Math.max(rootNode.leftNode.leftHeight, rootNode.leftNode.rightHeight) + 1;

        if (rootRightSubtree().isEmpty()) rootNode.rightHeight = 0;
        else rootNode.rightHeight = Math.max(rootNode.rightNode.rightHeight, rootNode.rightNode.leftHeight) + 1;

        //Will return true if the difference in balance is at 2 or more
        return Math.abs(rootNode.leftHeight - rootNode.rightHeight) > 1;
    }

    /**
     * Find the type of imbalance and then call a function to make the necessary change in the tree
     * Uses rotateLeft and rotateRight to make these changes
     */
    private void balance() {
        //Find the type of imbalance
        if (rootNode.leftHeight > rootNode.rightHeight) {
            //Left imbalance
            if (rootNode.leftNode.leftHeight > rootNode.leftNode.rightHeight) {
                //LL imbalance
                this.rotateRight();
            } else {
                //LR imbalance
                rootLeftSubtree().rotateLeft();
                this.rotateRight();
            }
        } else {
            //Right imbalance
            if (rootNode.rightNode.leftHeight > rootNode.rightNode.rightHeight) {
                //RL imbalance
                rootRightSubtree().rotateRight();
                this.rotateLeft();
            } else {
                //RR imbalance
                this.rotateLeft();
            }
        }
    }

    /**
     * Perform a left rotation around the given node
     * Since a right child must exist if this imbalance existed, can swap the items held within
     * and then update references accordingly. This removes the problem of needing to know if
     * a parent existed above to update
     */
    private void rotateLeft() {
        //Save the old top item, then swap it with the right childs item
        I oldTop = rootNode.item();
        rootNode.setItem(rootNode.rightNode.item());
        rootNode.rightNode.setItem(oldTop);

        //Update the references of possible child trees
        AVLNode<I> temp = rootNode.leftNode;
        rootNode.setLeftNode(rootNode.rightNode);
        rootNode.setRightNode(rootNode.leftNode.rightNode);
        rootNode.leftNode.setRightNode(rootNode.leftNode.leftNode);
        rootNode.leftNode.setLeftNode(temp);

        //Update heights of the trees that have changed (Only oldTop and its new leftChild)
        //Check child first since its height affects its parents height
        rootLeftSubtree().checkHeight();
        this.checkHeight();
    }

    /**
     * Perform a right rotation around the given node
     * This is done by swapping items and then updating the child references so that
     * it is not necessary to find the preexisting parent node of the critical node
     */
    private void rotateRight() {
        //Save the old top item, then swap it with the left childs item
        I oldTop = rootNode.item();
        rootNode.setItem(rootNode.leftNode.item());
        rootNode.leftNode.setItem(oldTop);

        //Update the references of all possible child trees
        AVLNode<I> temp = rootNode.rightNode;
        rootNode.setRightNode(rootNode.leftNode);
        rootNode.setLeftNode(rootNode.rightNode.leftNode);
        rootNode.rightNode.setLeftNode(rootNode.rightNode.rightNode);
        rootNode.rightNode.setRightNode(temp);

        //Update heights that could have changed, (Only the old top and its new rightChild)
        //Check child first since it's height influences it's parents height
        rootRightSubtree().checkHeight();
        this.checkHeight();
    }

    /**
     * Delete the item at the cursor. Parent must also be set to the parent node, if there is one.
     * Do this by replacing it with the in-order successor then deleting the in-order successor and recalculate heights
     * Preconditions: An item must exist at the cursor
     */
    @Override
    public void deleteItem() throws NoCurrentItem280Exception {
        if (!this.itemExists()) throw new NoCurrentItem280Exception("The cursor is not pointing to an item");
        this.deleteTarget(this.item());
        //After deletion, the item will be gone, so references should be set to null
        cursor = null;
        parent = null;
    }

    /**
     * Recursively go through the tree to find the item specified and then delete it
     * Private, so deletion only can be done with deleteItem
     * @param x The item to be deleted
     * @return
     */
    private void deleteTarget(I x) {
        if (this.rootItem().compareTo(x) == 0) {
            //Case for this node being the node to replace having children on both sides
            if (rootNode.rightHeight > 0 && rootNode.leftHeight > 0) {
                //Find node to replace with, but delete it before doing this
                cursor = this.rootNode;
                I replacement = findSuccessor();
                deleteTarget(replacement);
                rootNode.setItem(replacement);
            }

            //Case for left child
            else if (rootNode.leftHeight > 0) {
                AVLNode<I> child = rootNode.leftNode;
                rootNode.setLeftNode(null);
                if (parent != null) {
                    if (isLeft) parent.setLeftNode(child);
                    else parent.setRightNode(child);
                } else {
                    rootNode = child;
                }
            }

            //Case for right child
            else if (rootNode.rightHeight > 0) {
                AVLNode<I> child = rootNode.rightNode;
                rootNode.setRightNode(null);
                if (parent != null) {
                    if (isLeft) parent.setLeftNode(child);
                    else parent.setRightNode(child);
                } else rootNode = child;
            }

            //Case for node having no children
            else {
                if (parent == null) rootNode = null;
                else {
                    if (isLeft) parent.setLeftNode(null);
                    else parent.setRightNode(null);
                }
            }
        } else if (this.rootItem().compareTo(x) < 0) {
            //Case for the target being larger than the current item
            AVLTree280<I> rightTree = rootRightSubtree();
            rightTree.isLeft = false;
            rightTree.deleteTarget(x);
        } else {
            //Case for the target being smaller than the current item
            AVLTree280<I> leftTree = rootLeftSubtree();
            leftTree.isLeft = true;
            leftTree.deleteTarget(x);
        }
        //Check the balance to see if there is now an imbalance at this node
        if (this.checkHeight()) {
            this.balance();
        }
    }

    /**
     * Find the in-order successor of the given node and return its item
     * Resets the cursor to its original location
     *
     * @return AVLNode that is the in-order successor of the cursor
     */
    protected I findSuccessor() throws InvalidState280Exception {
        //Check preconditions
        if (!this.itemExists()) throw new InvalidState280Exception("Cannot find successor of an empty node");
        if (cursor.rightNode == null)
            throw new InvalidState280Exception("No right child, so in order successor would be above the current node");

        //Save cursor so it can be returned to it's previous node
        AVLNode<I> saved = cursor;

        //Successor is leftmost child of the right child, so go right and then left as long as possible
        cursor = cursor.rightNode;
        while (cursor.leftNode != null) cursor = cursor.leftNode;
        AVLNode<I> successor = cursor;
        cursor = saved;
        return successor.item();
    }

    /**
     * Points the cursor to the specified item. If it it not there, set it to null
     *
     * @param x item being sought
     */
    @Override
    public void search(I x) {
        if (searchRestart) {
            cursor = rootNode;
            parent = null;
        }

        //Move cursor right/left depending on searched item, until either found or pointing to null
        //Parent follows behind cursor, so when found it correctly points to the parent
        while (this.itemExists()) {
            if (this.item().compareTo(x) == 0) return;
            parent = cursor;
            if (this.item().compareTo(x) < 0) cursor = cursor.rightNode;
            else cursor = cursor.leftNode;
        }
    }

    /**
     * Returns whether or not the tree beginning at the given root contains the item being looked for
     * Does not point to the item
     *
     * @param x The item being searched for
     * @return boolean that is true if the item exists in the tree, false otherwise
     */
    @Override
    public boolean has(I x) {
        //Save the cursor to search without losing the current position
        AVLNode<I> saved = cursor;
        this.search(x);
        //If an item exists at the cursor then search found the item, because otherwise it would point to null
        if (this.itemExists()) {
            cursor = saved;
            return true;
        }
        cursor = saved;
        return false;
    }

    /**
     * Returns whether or not the two specified items are equal
     *
     * @param x item to be compared to y
     * @param y item to be compared to x
     * @return true if they are considered equal, false otherwise
     */
    @Override
    public boolean membershipEquals(I x, I y) {
        return x.compareTo(y) == 0;
    }

    /**
     * Set searches to restart
     */
    @Override
    public void restartSearches() {
        searchRestart = true;
    }

    /**
     * Set searches to resume from the current cursor position
     */
    @Override
    public void resumeSearches() {
        searchRestart = false;
    }

    /**
     * Checks if the tree is empty
     *
     * @return true if empty, false otherwise
     */
    @Override
    public boolean isEmpty() {
        return (rootNode == null);
    }

    /**
     * Checks if the tree if full
     *
     * @return false, since it has no maximum size
     */
    @Override
    public boolean isFull() {
        return false;
    }

    /**
     * Empty the tree by setting the root to point to null, effectively making it empty
     */
    @Override
    public void clear() {
        rootNode = null;
    }

    /**
     * Create a AVLTree that is the right subtree of the current one
     * Cursor and parent are set
     *
     * @return AVLTree that is rooted at the rightNode of the current rootNode
     */
    public AVLTree280<I> rootRightSubtree() {
        AVLTree280<I> newTree = new AVLTree280<>();
        newTree.rootNode = this.rootNode.rightNode();
        newTree.parent = this.rootNode;
        newTree.cursor = newTree.rootNode;
        return newTree;
    }

    /**
     * Create a AVLTree that is the left subtree of the current one
     *
     * @return AVLTree that is rooted at the leftNode of the current rootNode
     */
    public AVLTree280<I> rootLeftSubtree() {
        AVLTree280<I> newTree = new AVLTree280();
        newTree.rootNode = this.rootNode.leftNode();
        newTree.parent = this.rootNode;
        newTree.cursor = newTree.rootNode;
        return newTree;
    }

    /**
     * Return the item currently pointed to by the cursor
     * Preconditions: Must point to a node, not null
     *
     * @return The item pointed to of type I
     */
    @Override
    public I item() {
        if (!this.itemExists())
            throw new NoCurrentItem280Exception("THe cursor does not currently point to a node with an item");
        else return cursor.item();
    }

    /**
     * Checks to see if the cursor is currently pointing to a node
     *
     * @return false if cursor points to null, true otherwise
     */
    @Override
    public boolean itemExists() {
        if (cursor == null) return false;
        else return true;
    }

    /**
     * Finds and returns the item at the root
     * Preconditions: The tree is not empty
     *
     * @return Object of type I that is the item found in the rootNode
     */
    @Override
    public I rootItem() {
        if (this.isEmpty()) throw new ContainerEmpty280Exception("There is no node in the tree, so it has no rootItem");
        else return rootNode.item();
    }

    /**
     * Formats the tree to be a printable string
     *
     * @return String that represents the tree
     */
    @Override
    public String toString() {
        return this.toStringByLevel(0);
    }

    /**
     * Creates a string representation of the tree using recursion
     *
     * @param i int that is the current level of the node being looked at
     * @return String that when printed can represent the tree visually
     */
    private String toStringByLevel(int i) {
        String blanks = "";
        for (int j = 0; j < i; j++)
            blanks += "    ";

        String result = "";
        if (!isEmpty() && (!rootLeftSubtree().isEmpty() || !rootRightSubtree().isEmpty()))
            result += rootRightSubtree().toStringByLevel(i+1);

        result += "\n" + blanks + i + ": " ;
        if (isEmpty())
            result += "-";
        else
        {
            result += "(" + rootItem() + ")";
            if(rootNode.leftHeight != 0|| rootNode.rightHeight != 0) result += "  LHeight=" + rootNode.leftHeight + "  RHeight=" + rootNode.rightHeight;
            if (!rootLeftSubtree().isEmpty() || !rootRightSubtree().isEmpty())
                result += rootLeftSubtree().toStringByLevel(i+1);
        }
        return result;
    }


    public static void main(String[] args) {
        //Testing for AVLTree280
        System.out.println("Testing AVLTree280: \n\nCreating a AVLTree280 of Integers:\n");

        AVLTree280<Integer> myTree = new AVLTree280<>();

        //Testing isEmpty
        System.out.println("Ensuring that AVLTree280 reports as beings empty: \n");
        if (myTree.isEmpty()) System.out.println("AVLTree280 is empty.");
        else System.out.println("AVLTree280 is NOT empty.");

        //Testing insertion
        System.out.println("\nInserting 1, 3, 6, 9, 14, 67. In a normal binary tree this would result in a degenerate tree");
        System.out.println("For testing, after each insertion/deletion the tree will be printed, and changes are clearly verifiable. subtree heights are only printed it the node is not a leaf node.");
        System.out.println("\nInsert 1. No rotations necessary\n");
        myTree.insert(1);
        System.out.println(myTree + "\n");

        System.out.println("Insert 3. Imbalance of 1, but no rotation needed\n");
        myTree.insert(3);
        System.out.println(myTree + "\n");

        System.out.println("Insert 6. RR imbalance with 1 as critical node, Left rotation will be needed\n");
        myTree.insert(6);
        System.out.println(myTree + "\n");

        System.out.println("Insert 9. No rotation needed.\n");
        myTree.insert(9);
        System.out.println(myTree + "\n");

        System.out.println("Insert 14. RR imbalance with critical node 6. Left rotation will be needed.\n");
        myTree.insert(14);
        System.out.println(myTree + "\n");

        System.out.println("Insert 67. RR Imbalance with critical node 3. Left rotation will be needed.\nThis show that rotation works when the nodes being moved have child nodes\n");
        myTree.insert(67);
        System.out.println(myTree + "\n");

        //Causing LL imbalance
        System.out.println("Inserting smaller numbers to cause a LL imbalance at critical node 1.\n");
        System.out.println("Insert -1.\n");
        myTree.insert(-1);
        System.out.println(myTree + "\n");

        System.out.println("Insert -4 This causes a LL imbalance with critical node 1, so a right rotation will be performed\n");
        myTree.insert(-4);
        System.out.println(myTree + "\n");

        //Causing RL imbalance
        System.out.println("Inserting 50 to cause a RL imbalance at critical node 14.");
        System.out.println("Insert 50. Will require double left rotation to fix.\n");
        myTree.insert(50);
        System.out.println(myTree + "\n");

        //Testing delete
        System.out.println("Deletion is done by calling search(x) with x being the item being looked for, and then calling deleteItem() if that item exists.");
        System.out.println("Deleting 1. This tests deletion on a node with no children. No rotation should occur.\n");
        myTree.search(1);
        if(myTree.itemExists()) myTree.deleteItem();
        else System.out.println("ERROR: itemExists returned false incorrectly after search for 1.");
        System.out.println(myTree + "\n");

        //Testing delete that requires a rebalance
        System.out.println("Deleting 6. Again is a node with no children, but a LL imbalance around 3 will be caused, and should be rebalanced.\n");
        myTree.search(6);
        if(myTree.itemExists()) myTree.deleteItem();
        else System.out.println("ERROR: itemExists returned false incorrectly after search for 6.");
        System.out.println(myTree + "\n");

        //Testing delete on node with 2 children
        System.out.println("Deleting 9. Should be replaced by 14 and should not cause an imbalance.\n");
        myTree.search(9);
        if(myTree.itemExists()) myTree.deleteItem();
        else System.out.println("ERROR: itemExists returned false incorrectly after search for 9");
        System.out.println(myTree + "\n");

        //Testing delete on node with 1 child
        System.out.println("Delete 50. Since it has just 1 child it should be replaced by that child.\n");
        myTree.search(50);
        if(myTree.itemExists()) myTree.deleteItem();
        else System.out.println("ERROR: itemExists returned false incorrectly after search for 50.");
        System.out.println(myTree + "\n");

        //Testing smaller methods
        System.out.println("Now that insert and delete methods are tested for basic functionality, test edge cases and other methods.\n");

        //Testing clear() method
        System.out.println("Testing clear method on existing tree");
        myTree.clear();
        System.out.println(myTree + "\n");
        System.out.println("Tree is empty, which is correct.");

        //Testing delete edge cases
        System.out.println("\nTesting for edge cases of delete method.");
        System.out.println("First will insert 4 to so there is something to be deleted.");
        myTree.insert(4);
        System.out.println(myTree + "\n");

        System.out.println("Now try to call deleteItem after searching for 6. This should throw an error, which will be printed\n");
        try{
            myTree.search(6);
            myTree.deleteItem();
        }
        catch(Exception e){
            System.out.println("Error caught: " + e);
        }
        System.out.println(myTree + "\n\nIt is clear that the tree was not changed.");

        System.out.println("Try inserting 4. This should throw an error since the AVLTree cannot have duplicate items.\n");
        try{
            myTree.insert(4);
        }
        catch(Exception e){
            System.out.println("Error caught: " + e);
        }
        System.out.println(myTree + "\n\nThe item was not inserted, which is correct functionality.\n");

        System.out.println("Now delete 4 and ensure that the tree is empty by checking itemExists() and isEmpty()");
        myTree.search(4);
        myTree.deleteItem();
        System.out.println(myTree + "\n");
        if(myTree.itemExists()) System.out.println("itemExists returned true when the tree should have been emptied");
        else if(!myTree.isEmpty()) System.out.println("isEmpty returned false when the tree should have been made empty by the deletion.");
        else System.out.println("isEmpty() and itemExists() returned expected results.\n\n");
        System.out.println("This is the end of my testing.");
    }
}

