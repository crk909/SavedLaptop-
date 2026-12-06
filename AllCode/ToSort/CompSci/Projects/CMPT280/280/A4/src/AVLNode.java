//Corbin Knipfel, 11232884, crk909

import lib280.tree.BinaryNode280;

public class AVLNode<I extends Comparable<? super I>> extends BinaryNode280<I>  {

    protected AVLNode<I> leftNode;
    protected AVLNode<I> rightNode;
    protected int leftHeight;
    protected int rightHeight;


    public AVLNode(I x) {
        super(x);
        leftHeight = 0;
        rightHeight = 0;
        rightNode = null;
        leftNode = null;
    }

    public I item() {
        return this.item;
    }

    public void setLeftHeight(int leftHeight) {
        this.leftHeight = leftHeight;
    }

    public void setRightHeight(int rightHeight) {
        this.rightHeight = rightHeight;
    }

    public AVLNode<I> leftNode() {
        return leftNode;
    }

    public AVLNode<I> rightNode() {
        return rightNode;
    }

    public void setLeftNode(AVLNode<I> x) {
        this.leftNode = x;
    }

    public void setRightNode(AVLNode<I> x) {
        this.rightNode = x;
    }

    public void setItem(I x){
        this.item = x;
    }



    public static void main(String[] args) {
        AVLNode<Integer> intNode = new AVLNode<Integer>(4);
        System.out.println(intNode.item()); //4
        AVLNode<Integer> nextNode = new AVLNode<Integer>(3);
        intNode.setLeftNode(nextNode);
        intNode = intNode.leftNode();
        System.out.println(intNode.item()); //3
        intNode.setItem(1);
        System.out.println(intNode.item()); //1
    }


}
