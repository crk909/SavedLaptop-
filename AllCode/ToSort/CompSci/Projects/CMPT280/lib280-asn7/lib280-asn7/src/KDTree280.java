//Corbin Knipfel, 11232884, crk909

import lib280.base.NDPoint280;
import lib280.exception.ContainerEmpty280Exception;
import lib280.list.LinkedList280;
import lib280.tree.SimpleTree280;

/**
 * This tree can hold points of any dimension greater than 0
 * This does not support insertion or deletion after the fact, only building with a given set of points
 * Sorts each dimension by the level % dim, partitioning into sections which can be searched easier
 */
public class KDTree280 implements SimpleTree280<KDNode280>{

    /**
     * KDNode280 that is the root of the tree
     */
    KDNode280 rootNode;

    /**
     * Level that the root of this subtree is at. If 0, this is the main tree, not a subtree
     */
    int level;

    /**
     * Dimension of the points/sorting that this tree is using
     */
    int dim;

    /**
     * Create a new KDtree280 with the given points between specified indexes
     *
     * @param points array of NDPoint280 to build tree out of
     * @param dim dimension of this tree
     */
    public KDTree280(NDPoint280[] points, int dim){
        this.dim = dim;
        this.level = 0;

        //Call helper function which builds the rootNode and recursively builds the children as well
        setRootNode(kdtree(points, 0, points.length-1, 0));
    }

    /**
     * Create a new KDTree from given node. This is for trees that are not the main root
     * @param givenRoot KDNode to be root of tree
     * @param dim Dimension of the tree
     * @param level Level of this tree
     */
    private KDTree280(KDNode280 givenRoot, int dim, int level){
        setRootNode(givenRoot);
        this.dim = dim;
        this.level = level;
    }

    /**
     * Getter for the root item
     * @return KDNode that is the root of this tree
     */
    public KDNode280 rootItem(){
        return rootNode;
    }

    /**
     * Set the root to the given node
     * @param rootNode KDNode to set the root to
     */
    private void setRootNode(KDNode280 rootNode) {
        this.rootNode = rootNode;
    }

    @Override
    public KDTree280 rootRightSubtree() throws ContainerEmpty280Exception {
        if(this.isEmpty()) throw new ContainerEmpty280Exception("Cannot get subtree when root of tree is already empty.");
        return new KDTree280(rootItem().rightNode(), this.dim, level+1);
    }

    @Override
    public KDTree280 rootLeftSubtree() throws ContainerEmpty280Exception {
        if(this.isEmpty()) throw new ContainerEmpty280Exception("Cannot get subtree when root of tree is already empty.");
        return new KDTree280(rootItem().leftNode(), this.dim, level+1);
    }

    @Override
    public boolean isFull() {
        //Since this cannot currently have items added to it, I chose to say it is full
        return true;
    }

    @Override
    public boolean isEmpty() {
        return (rootItem() == null);
    }

    @Override
    public void clear() {
        setRootNode(null);
    }

    private KDNode280 kdtree(NDPoint280[] points, int sectionLeft, int sectionRight, int depth){
        //If left is bigger than right, then there is no tree to build
        if(sectionLeft > sectionRight){
            return null;
        }

        //If left and right are same index, then node just holds that point with no children
        if(sectionRight == sectionLeft){
            return new KDNode280(points[sectionLeft]);
        }

        //Otherwise use jSmallest to partition and get median, then recurse to build smaller sections
        else{
            //Integer that is the index of the variables that will be used for sorting at this level
            int dimSort = depth % dim;
            int wantedMedian = (sectionLeft + sectionRight)/2;

            //Will partition the points so median at j and smaller to left, bigger to right
            jSmallest(points, sectionLeft, sectionRight, dimSort, wantedMedian);

            KDNode280 newNode =  new KDNode280(points[wantedMedian]);
            newNode.setLeftNode(kdtree(points, sectionLeft, wantedMedian-1, depth+1));
            newNode.setRightNode(kdtree(points, wantedMedian+1, sectionRight, depth+1));
            return newNode;
        }
    }


    /**
     * Partition the given section of the point array to set up the section such that for a given axis
     * there is a position where everything to the right is greater or equal and everything left is lesser or equal
     * This picks the rightmost index in the section as the index to partition by, so it will not always be partitioned
     * to the middle.
     * @param points Array of NDPoints to partition
     * @param firstIndex Left index to partition by
     * @param lastIndex Right index to partition by
     * @param axis Variable that it should be sorted by
     * @return int that the point it is partitioned by
     */
    private int partition(NDPoint280[] points, int firstIndex, int lastIndex, int axis){
        int pivotIndex = lastIndex;
        int swapIndex = firstIndex;
        NDPoint280 temp;


        //Iterate through the array of points, from the first until the second to last, and compare with pivot
        //If they are not greater than pivot, switch them with the swapPosition and increment the swapPosition counter
        for(int curIndex = firstIndex; curIndex < lastIndex; curIndex++){
            if(points[curIndex].compareByDim(axis, points[pivotIndex]) != 1){
                temp = points[curIndex];
                points[curIndex] = points[swapIndex];
                points[swapIndex] = temp;
                swapIndex++;
            }
        }

        //Exchange the swap index for the pivot.
        //Now everything to left of the pivot's new position is smaller and everything to it's right is greater
        temp = points[pivotIndex];
        points[pivotIndex] = points[swapIndex];
        points[swapIndex] = temp;

        //Return the index that the pivot index is now located at
        return swapIndex;
    }

    /**
     * Calls partition on the given section as many times as necessary so that it is partitioned at the median
     * @param points Array of points to be sorted
     * @param firstIndex left index of the section to sort
     * @param lastIndex right index of the section to sort
     * @param dimSort Dimension to sort by
     * @param j index that it should be partitioned by, which is the medium of the section
     */
    private void jSmallest(NDPoint280[] points, int firstIndex, int lastIndex, int dimSort, int j){
        if(lastIndex > firstIndex){

            //Partition the subarray using last element as the pivot point
            int pivotIndex = partition(points, firstIndex, lastIndex, dimSort);

            //This will tell as at which position the partition is centered on
            //If it is not centered on j, then partition whichever side the jth element is on until partition is on j
            //No need to partition entirely again, since only portion with j needs to be reordered

            if(pivotIndex > j){
                jSmallest(points, firstIndex, pivotIndex-1, dimSort, j);
            }

            else if (pivotIndex < j){
                jSmallest(points, pivotIndex+1, lastIndex, dimSort, j);
            }

            //After possible recursion, given section of array is partitioned by index j
        }
    }

    /**
     * Search the tree to find all points within the given range
     * @param smallPoint Point containing the smaller bounds to search by for each of the dimensions
     * @param bigPoint Point containing the larger bounds to search by for each of the dimensions
     * @param results LinkedList280 to add the points to that meet the criteria
     */
    public void lookup(NDPoint280 smallPoint, NDPoint280 bigPoint, LinkedList280<NDPoint280> results){
        if(this.isEmpty()) return;

        //Find dimension to compare by
        int sortDim = this.level % this.dim;

        //Compare small to root. If root smaller than small, no need to look in left subtree
        if(rootItem().item().compareByDim(sortDim, smallPoint) != -1) {
            rootLeftSubtree().lookup(smallPoint, bigPoint, results);
        }

        //Compare big to root. If root larger than big, no need to look in right subtree
        if(rootItem().item().compareByDim(sortDim, bigPoint) != 1){
            rootRightSubtree().lookup(smallPoint, bigPoint, results);
        }

        //Check if this point fits the requirements to be in the set. If so add it to the List
        boolean inSearch = true;
        for(int i = 0; i < dim; i++){
            if(rootItem().item().compareByDim(i, smallPoint) == -1) inSearch = false;
            if(rootItem().item().compareByDim(i, bigPoint) == 1) inSearch = false;
        }
        if(inSearch) results.insertFirst(rootItem().item());
    }

    @Override
    public String toString() {
        if(this.rootItem() == null) return "";
        else{
            return toStringByLevel(1);
        }
    }

    /**
     * Recursively create a string that is a visual representation of the tree
     * @param i Level of the tree that is currently visiting
     * @return String that can be printed to give a visual representation of the tree
     */
    protected String toStringByLevel(int i){
        String result = "";

        //Set up string for this node
        String currentLine = "\n";
        for(int j = 0; j < i-1; j++){
            currentLine += "      ";
        }
        currentLine += i + ":  ";
        //If empty, no need to recurse
        if(this.isEmpty()){
            currentLine += " -";
            return currentLine;
        }

        //Visit Left
        result += rootRightSubtree().toStringByLevel(i+1);

        //Add this Node
        currentLine += rootItem().item().toString();
        result += currentLine;

        //Visit Right
        result += rootLeftSubtree().toStringByLevel(i+1);

        return result;
    }

    public static void main(String[] args){

        //Creating a kd tree with 2 dimensions
        //Making the array of points
        System.out.println("Making a 2D tree with following points:\n");
        NDPoint280 point1 = new NDPoint280(new Double[]{5.0, 2.0});
        NDPoint280 point2 = new NDPoint280(new Double[]{9.0, 10.0});
        NDPoint280 point3 = new NDPoint280(new Double[]{11.0, 1.0});
        NDPoint280 point4 = new NDPoint280(new Double[]{4.0, 3.0});
        NDPoint280 point5 = new NDPoint280(new Double[]{2.0, 12.0});
        NDPoint280 point6 = new NDPoint280(new Double[]{3.0, 7.0});
        NDPoint280 point7 = new NDPoint280(new Double[]{1.0, 5.0});
        NDPoint280 point8 = new NDPoint280(new Double[]{6.0, 13.0});
        NDPoint280 point9 = new NDPoint280(new Double[]{5.0, 1.0});
        NDPoint280 point10 = new NDPoint280(new Double[]{12.0, 3.0});
        NDPoint280 point11 = new NDPoint280(new Double[]{1.0, 9.0});
        NDPoint280[] points2dim = new NDPoint280[]{point1, point2, point3, point4, point5, point6, point7, point8, point9, point10, point11};

        //Displaying the points that will be in the tree
        for(int i = 0; i < points2dim.length; i++){
            System.out.println(points2dim[i]);
        }

        //Creating and printing the tree
        KDTree280 T = new KDTree280(points2dim,2);
        System.out.println("\nVisual representation of the 2D tree: \n" + T + "\n\n");


        //Demonstrating that it works with 4 dimensional points

        //Creating points for 4D tree
        System.out.println("Making a 4D tree with following points:\n");
        NDPoint280 p1 = new NDPoint280(new Double[]{1.0, 5.0, 3.0, 11.0});
        NDPoint280 p2 = new NDPoint280(new Double[]{4.0, 3.0, 4.0, 6.0}); //
        NDPoint280 p3 = new NDPoint280(new Double[]{9.0, 7.0, 3.0, 7.0}); //
        NDPoint280 p4 = new NDPoint280(new Double[]{7.0, 4.0, 3.0, 7.0}); //
        NDPoint280 p5 = new NDPoint280(new Double[]{10.0, 12.0, 6.0, 4.0}); //
        NDPoint280 p6 = new NDPoint280(new Double[]{4.0, 6.0, 2.0, 11.0});
        NDPoint280 p7 = new NDPoint280(new Double[]{1.0, 12.0, 4.0, 7.0});
        NDPoint280 p8 = new NDPoint280(new Double[]{8.0, 3.0, 2.0, 9.0});
        NDPoint280 p9 = new NDPoint280(new Double[]{11.0, 7.0, 4.0, 4.0}); //
        NDPoint280 p10 = new NDPoint280(new Double[]{9.0, 6.0, 4.0, 7.0}); //
        NDPoint280 p11 = new NDPoint280(new Double[]{2.0, 4.0, 8.0, 4.0});
        NDPoint280 p12 = new NDPoint280(new Double[]{9.0, 6.0, 3.0, 1.0});
        NDPoint280[] points4dim = new NDPoint280[]{p1,p2,p3,p4,p5,p6,p7,p8,p9,p10,p11,p12};

        //Displaying the points that will be in the tree
        for(int i = 0; i < points4dim.length; i++){
            System.out.println(points4dim[i]);
        }


        //Creating and printing the tree
        KDTree280 T2 = new KDTree280(points4dim, 4);
        System.out.println("\nThe visual representation of the 4D tree: \n" + T2 + "\n\n");



        //Testing the search function on the 4D tree
        NDPoint280 searchSmall = new NDPoint280(new Double[]{2.0, 2.0, 3.0, 4.0});
        NDPoint280 searchLarge = new NDPoint280(new Double[]{8.0, 5.0, 8.0, 6.0});

        LinkedList280<NDPoint280> searchResults = new LinkedList280<>();

        T2.lookup(searchSmall, searchLarge, searchResults);
        System.out.println("\nPerforming search for points with coordinates between " + searchSmall + " and " + searchLarge + ". \nPoints found: ");
        System.out.println(searchResults);

        //Set variables up again to be reused
        searchSmall = new NDPoint280(new Double[]{4.0, 3.0, 3.0, 4.0});
        searchLarge = new NDPoint280(new Double[]{14.0, 12.0, 11.0, 8.0});
        searchResults = new LinkedList280<>();

        T2.lookup(searchSmall, searchLarge, searchResults);
        System.out.println("\nPerforming search for points with coordinates between " + searchSmall + " and " + searchLarge + ". \nPoints found: ");
        System.out.println(searchResults);

        //Set variables again for 3rd search
        searchSmall = new NDPoint280(new Double[]{7.0, 3.0, 3.0, 1.0});
        searchLarge = new NDPoint280(new Double[]{9.0, 5.0, 5.0, 12.0});
        searchResults = new LinkedList280<>();

        T2.lookup(searchSmall, searchLarge, searchResults);
        System.out.println("\nPerforming search for points with coordinates between " + searchSmall + " and " + searchLarge + ". \nPoints found: ");
        System.out.println(searchResults);

    }
}
