//Corbin Knipfel, crk909, 11232884

import lib280.base.NDPoint280;
import lib280.tree.BinaryNode280;

/**
 * These are specified Binary nodes that can only hold NDPoint280s. This allows the
 * classes that use these to know that their nodes contain NDPoint280s so they
 * can be compared to each other
 */
public class KDNode280 extends BinaryNode280<NDPoint280> {

    /**
     * Create a new KDNode280 that holds the given NDPoint280 as its data
     * @param initData NDPoint280 that should be stored in this node
     */
    public KDNode280(NDPoint280 initData){
        super(initData);
    }

    /**
     * Create a KDNode that holds the given data and sets its left and right attributes as well
     * @param initData NDPoint280 that is the data to be stored in the node
     * @param givenLeft KDNode280 that is to be the left child
     * @param givenRight KDNode280 that is to be the right child
     */
    public KDNode280(NDPoint280 initData, KDNode280 givenLeft, KDNode280 givenRight){
        super(initData);
        this.setLeftNode(givenLeft);
        this.setRightNode(givenRight);
    }

    /**
     * Return the KDNode280 that is to the left of this node
     * @return KDNode280 that is to the left
     */
    public KDNode280 leftNode(){
        return (KDNode280) this.leftNode;
    }

    /**
     * Return the KDNode280 that is to the right of this node
     * @return KDNode280 that is to the right
     */
    public KDNode280 rightNode(){
        return (KDNode280) this.rightNode;
    }

}
