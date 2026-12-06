sealed trait Tree[+A]
case class Leaf[+A] (value: A) extends Tree[A]
case class Branch[+A] (left: Tree[A], right: Tree[A], value: A) extends Tree[A]

object problem2 {

    def inOrder[A] (t: Tree[A]): List[A] = t match{
        case Leaf(null) => Nil;
        case Leaf(a) => List(a);
        case Branch(l,r,v) => inOrder(l) ::: List(v) ::: inOrder(r); 
    }

    def preOrder[A] (t: Tree[A]): List[A] = t match{
        case Leaf(null) => Nil;
        case Leaf(a) => List(a);
        case Branch(l,r,v) => List(v) ::: preOrder(l) ::: preOrder(r);
    }

    def postOrder[A] (t: Tree[A]): List[A] = t match{
        case Leaf(null) => Nil;
        case Leaf(a) => List(a);
        case Branch(l,r,v) => postOrder(l) ::: postOrder(r) ::: List(v);
    }

    def search[A] (t: Tree[A], find: A): Boolean = t match {
        case Leaf(a) => a == find;
        case Branch(l,r,v) if v == find => true;
        case Branch(l,r,v) => search(l, find) || search(r, find);
    }

    def replace[A] (t: Tree[A], before: A, after: A): Tree[A] = t match{
        case Leaf(a) if a == before => Leaf(after);
        case Leaf(a) => t;
        case Branch(l,r,v) if v == before => {
            Branch(replace(l,before,after), replace(r,before,after),after);
        }
        case Branch(l,r,v) => {
            Branch(replace(l,before,after), replace(r,before,after),v);
        }
    }
    
    def main(args: Array[String]):Unit = {
        

        //Setup some trees for later testing
        var tree1 = Branch(
                        Branch(
                            Leaf(2),
                            Branch(
                                Leaf(3),
                                Leaf(4),
                                8
                            ),
                            11
                        ),
                        Leaf(1),
                        5
                    );

        var tree2 = Branch(
                        Branch(
                            Branch(
                                Leaf(1),
                                Leaf(3),
                                2
                            ),
                            Branch(
                                Leaf(5),
                                Leaf(7),
                                6
                            ),
                            4
                        ),
                        Branch(
                            Branch(
                                Leaf(9),
                                Leaf(11),
                                10
                            ),
                            Branch(
                                Leaf(13),
                                Leaf(15),
                                14
                            ),
                            12
                        ),
                        8
                    );

        var tree3 = Leaf(1);

        //Testing
        var inorder1 = inOrder(tree1);
        var preorder1 = preOrder(tree1);
        var postorder1 = postOrder(tree1);

        var inorderex1 = List(2,11,3,8,4,5,1);
        var preorderex1 = List(5,11,2,8,3,4,1);
        var postorderex1 = List(2,3,4,8,11,1,5);

        if(inorder1.equals(inorderex1))
            println("Inorder 1 Success");
        else println("Inorder 1 Failed");

        if(preorder1.equals(preorderex1))
            println("Preorder 1 Success");
        else println("Preorder 1 Failed");

        if(postorder1.equals(postorderex1))
            println("Postorder 1 Success");
        else println("Postorder 1 Failed");

        
        var inorder2 = inOrder(tree2);
        var preorder2 = preOrder(tree2);
        var postorder2 = postOrder(tree2);

        var inorderex2 = List(1,2,3,4,5,6,7,8,9,10,11,12,13,14,15);
        var preorderex2 = List(8,4,2,1,3,6,5,7,12,10,9,11,14,13,15);
        var postorderex2 = List(1,3,2,5,7,6,4,9,11,10,13,15,14,12,8);


        if(inorder2.equals(inorderex2))
            println("Inorder 2 Success");
        else println("Inorder 2 Failed");

        if(preorder2.equals(preorderex2))
            println("Preorder 2 Success");
        else println("Preorder 2 Failed");

        if(postorder2.equals(postorderex2))
            println("Postorder 2 Success");
        else println("Postorder 2 Failed");

        var inorder3 = inOrder(tree3);
        var preorder3 = preOrder(tree3);
        var postorder3 = postOrder(tree3);

        var inorderex3 = List(1);
        var preorderex3 = List(1);
        var postorderex3 = List(1);

        if(inorder3.equals(inorderex3))
            println("Inorder 3 Success");
        else println("Inorder 3 Failed");

        if(preorder3.equals(preorderex3))
            println("Preorder 3 Success");
        else println("Preorder 3 Failed");

        if(postorder3.equals(postorderex3))
            println("Postorder 3 Success");
        else println("Postorder 3 Failed");


        //Testing Search 
        if(search(tree1, 5)) println("Search Test 1 Success");
        if(search(tree1, 2)) println("Search Test 2 Success");
        if(search(tree1, 8)) println("Search Test 3 Success");
        if(!search(tree1, 10)) println("Search Test 4 Success");

        if(search(tree2, 1)) println("Search Test 5 Success");
        if(search(tree2, 8)) println("Search Test 6 Success");
        if(search(tree2, 14)) println("Search Test 7 Success");
        if(!search(tree2, 17)) println("Search Test 8 Success");

        if(search(tree3, 1)) println("Search Test 9 Success");
        if(!search(tree3, 2)) println("Search Test 10 Success");
        
        //Testing Replace
        var replacetest1 = replace(tree1,8,2);
        var replaceex1 = List(2, 11, 3, 2, 4, 5, 1);
        if(inOrder(replacetest1).equals(replaceex1)) println("Replace Test 1 Success");
        else println("Replace Test 1 Failed");


        var replacetest2 = replace(tree1,12,1);
        var replaceex2 = List(2, 11, 3, 8, 4, 5, 1);
        if(inOrder(replacetest2).equals(replaceex2)) println("Replace Test 2 Success");
        else println("Replace Test 2 Failed");


        var replacetest3 = replace(tree3, 1, 9);
        var replaceex3 = List(9);
        if (inOrder(replacetest3).equals(replaceex3)) println("Replace Test 3 Success");
        else println("Replace Test 3 Failed");

        
        var tree4 = replace(tree2, 4,11);      
        var replacetest4 = replace(tree4, 11, 13);
        var replaceex4 = List(1,2,3,13,5,6,7,8,9,10,13,12,13,14,15);
        if (inOrder(replacetest4).equals(replaceex4)) println("Replace Test 4 Success");
        else println("Replace Test 4 Failed");

        
        //Testing all methods with a null leaf
        val treeNo = Branch(
                        Branch(
                            Leaf(null),
                            Branch(
                                Leaf(2),
                                Leaf(4),
                                8
                            ),
                            11
                        ),
                        Leaf(2),
                        1
                    );

            
        var nullin = inOrder(treeNo);
        var nullinex = List(11, 2, 8, 4, 1, 2);
        if(nullin.equals(nullinex)) println("Inorder on Tree with null Leaf Success");
        else println("Inorder on Null leaf FAILED");

        var nullpre = preOrder(treeNo);
        var nullpreex = List(1, 11, 8, 2, 4, 2);
        if(nullpre.equals(nullpreex)) println("Preorder on Tree with null Leaf Success");
        else println("Preorder on Null leaf FAILED");

        var nullpost = postOrder(treeNo);
        var nullpostex = List(2, 4, 8, 11, 2, 1);
        if(nullpost.equals(nullpostex)) println("Postorder on Tree with null Leaf Success");
        else println("Postorder on Null leaf FAILED");

        var nullrep = replace(treeNo, 2, 4);
        var replaceorder = inOrder(nullrep);
        var replaceorderex = List(11,4,8,4,1,4);
        if(replaceorder.equals(replaceorderex)) println("Replace on tree with null leaf success");
        else println("Replace on tree with null Leaf FAILED");

        var repnull = replace(nullrep, null, 5);
        var removednull = inOrder(repnull);
        var removednullex = List(5, 11, 4, 8, 4, 1, 4);
        if(removednull.equals(removednullex)) println("Replacing the null value on a null leaf Success");
        else println("Replace of null value FAILED");

        if (search(treeNo, 8)) println("Search for value on tree with null leaf Success");
        else println("Search for value on tree with null leaf Failed");

        if (!search(treeNo, 12)) println("Search for non-existent value on tree with null leaf Success");
        else println("Search for non-existant value on tree with null leaf Failed");


    }


}


