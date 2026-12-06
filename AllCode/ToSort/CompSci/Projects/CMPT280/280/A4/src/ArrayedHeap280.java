//Corbin Knipfel, crk909, 11232884

import lib280.base.Dispenser280;
import lib280.exception.ContainerFull280Exception;
import lib280.exception.DuplicateItems280Exception;
import lib280.exception.NoCurrentItem280Exception;
import lib280.tree.ArrayedBinaryTree280;

public class ArrayedHeap280<I extends Comparable<? super I>> extends ArrayedBinaryTree280<I> implements Dispenser280<I> {

    public ArrayedHeap280(int i){
        super(i);
        items = (I[]) new Comparable[capacity+1];
        currentNode = 1;
    }

    @Override
    public void deleteItem() throws NoCurrentItem280Exception {
        if(this.isEmpty()) throw new NoCurrentItem280Exception("Cannot delete when no item exists in the Heap.");
        if(count == 1){
            items[1] = null;
            currentNode = 0;
            count = 0;
            return;
        }
        items[1] = items[count];
        items[count] = null;
        count --;
        int currentPosition = 1;
        I left;
        I right;
        int comparison;

        while(true){

            if(currentPosition*2 <= capacity)left = items[findLeftChild(currentPosition)];
            else left = null;
            if(currentPosition*2 < capacity)right = items[findRightChild(currentPosition)];
            else right = null;

            if(left != null && right != null) {
                comparison = left.compareTo(right);

                if (comparison == 1) {
                    if (items[currentPosition].compareTo(left) == 1) break;
                    else {
                        items[findLeftChild(currentPosition)] = items[currentPosition];
                        items[currentPosition] = left;
                        currentPosition = findLeftChild(currentPosition);
                    }
                } else {
                    if (items[currentPosition].compareTo(right) == 1) break;
                    else {
                        items[findRightChild(currentPosition)] = items[currentPosition];
                        items[currentPosition] = right;
                        currentPosition = findRightChild(currentPosition);
                    }
                }
            }
            else if(right != null){
                if(items[currentPosition].compareTo(right) == 1) break;
                else {
                    items[findRightChild(currentPosition)] = items[currentPosition];
                    items[currentPosition] = right;
                    currentPosition = findRightChild(currentPosition);
                }
            }
            else if(left != null){
                if(items[currentPosition].compareTo(left) == 1) break;
                else {
                    items[findLeftChild(currentPosition)] = items[currentPosition];
                    items[currentPosition] = left;
                    currentPosition = findLeftChild(currentPosition);
                }
            }
            else break;
        }

    }

    @Override
    public void insert(I x) throws ContainerFull280Exception, DuplicateItems280Exception {
        //If full, insertion is impossible so throw an error
        if(this.isFull()) throw new ContainerFull280Exception("Cannot insert into a full tree.");

        //If empty, set cursor to the root of the tree before setting it
        if(this.isEmpty()){
            currentNode = 1;
        }

        //Testing if the item already exists within the list
        else{
            for(int i = 1; i <= count ; i++) {
                if(x.compareTo(items[i])==0) throw new DuplicateItems280Exception("The item to be inserted is already present in the container");
            }
        }

        //Insert the item at the lowest empty node
        int currentPosition = count + 1;
        int parentPosition = findParent(currentPosition);
        I temp;
        items[currentPosition] = x; //Insert the item at the end of the position

        //Swap node with parent until it no longer holds a greater value
        while (parentPosition != 0 ){
            //Once the parent position is greater than the current, the head property is held
            if(items[parentPosition].compareTo(items[currentPosition]) == 1) break;

            //Otherwise swap the values of the currentPosition and its parent
            temp = items[parentPosition];
            items[parentPosition] = items[currentPosition];
            items[currentPosition] = temp;

            //Update the values of the two indices
            currentPosition = parentPosition;
            parentPosition = findParent(currentPosition);
        }
        count++;
    }

    /**
     * Helper for the regression test.  Verifies the heap property for all nodes.
     */
    private boolean hasHeapProperty() {
        for(int i=1; i <= count; i++) {
            if( findRightChild(i) <= count ) {  // if i Has two children...
                // ... and i is smaller than either of them, , then the heap property is violated.
                if( items[i].compareTo(items[findRightChild(i)]) < 0 ) return false;
                if( items[i].compareTo(items[findLeftChild(i)]) < 0 ) return false;
            }
            else if( findLeftChild(i) <= count ) {  // if n has one child...
                // ... and i is smaller than it, then the heap property is violated.
                if( items[i].compareTo(items[findLeftChild(i)]) < 0 ) return false;
            }
            else break;  // Neither child exists.  So we're done.
        }
        return true;
    }

    /**
     * Regression test
     */
    public static void main(String[] args) {

        ArrayedHeap280<Integer> H = new ArrayedHeap280<Integer>(10);

        // Empty heap should have the heap property.
        if(!H.hasHeapProperty()) System.out.println("Does not have heap property.");

        // Insert items 1 through 10, checking after each insertion that
        // the heap property is retained, and that the top of the heap is correctly i.
        for(int i = 1; i <= 10; i++) {
            H.insert(i);
            if(H.item() != i) System.out.println("Expected current item to be " + i + ", got " + H.item());
            if(!H.hasHeapProperty()) System.out.println("Does not have heap property.");
        }

        // Remove the elements 10 through 1 from the heap, checking
        // after each deletion that the heap property is retained and that
        // the correct item is at the top of the heap.
        for(int i = 10; i >= 1; i--) {
            // Remove the element i.
            H.deleteItem();
            // If we've removed item 1, the heap should be empty.
            if(i==1) {
                if( !H.isEmpty() ) System.out.println("Expected the heap to be empty, but it wasn't.");
            }
            else {
                // Otherwise, the item left at the top of the heap should be equal to i-1.
                if(H.item() != i-1) System.out.println("Expected current item to be " + i + ", got " + H.item());
                if(!H.hasHeapProperty()) System.out.println("Does not have heap property.");
            }
        }

        System.out.println("Regression Test Complete.");
    }
}
