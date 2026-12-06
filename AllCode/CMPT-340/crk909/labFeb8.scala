object labFeb8 {
    def multiplyList(a: List[Int], b: List[Int]): List[Int] = (a,b) match {
        case (Nil, Nil) => Nil
        case (a,b) if a.length != b.length => sys.error("list lengths not equal")
        case (x :: xs, y :: ys) => x*y :: multiplyList(xs,ys)
    }

    def addPairwise(a: List[Int], b: List[Int]): List[Int] = (a,b) match {
        case (Nil, Nil) => Nil
        case (a,b) if a.length != b.length => sys.error("list lengths not equal");
        case (x :: xs, y :: ys) => x.+(y) :: addPairwise(xs,ys);   
    }

    def reverseList(a: List[Int]): List[Int] = a match{
        case Nil => Nil
        // case h :: t => reverseList(t) :: h
        case x :: xs => reverseList(xs) ++ List(x) 
            //This is append in standard notation
            // ::: also works for append. This is essentially folding in disguise           
    }

    def main(args: Array[String]) = {
        var list1 = List(1,2,3,4);
        var list2 = List(5,6,7,8);
        var listE = List();
        var listX = List(1,2,3);

        println(multiplyList(list1,list2));
        println(multiplyList(list1, listE));
        println("Nil was returned")
        println(multiplyList(list1, listX));

    }

    // List methods References:
    //
    // def take(n: Int): List[A]
        // Returns a list consisting of the first n elements of this

    //def takeWhile(f: A => Boolean): List[A]
        // Returns a list containing a largest prefix of the list where all elements pass predicate f

        //mylist = List(1,2,3,4,5)
        //mylist.takeWhile(x => x < 4)
            //result is [1,2,3]
    
    //def forall(f: A => Boolean): Boolean
        // Returns True if ALL elements of the list pass the predicate f

        //mylist.forall(x => x < 5)


    //def exists(f: A => Boolean): Boolean
        //Returns true if ANY element satisfies the predicate

    //def drop(n) returns list with first n elements removed
    //def head() returns first element of list
    //def last() returns last element
    //def tail() returns list without head ( same as drop(1) )




    //Test case for 2 empty lists
    
    // val ls1 = List();
    // val ls2 = List();

    // val expected = List();
    // val result = shuffle(ls1,ls2);
    
    // if (expected.equals(result))
    //     println("Test successful")
    // else println("Test unsuccesfful")


    //Test case for nshuffle
    // val ls = List(1,2,3,4,5,6)
    // val n = 3

    // val expected = List(1,2,3,4,5,6)
    // val result = nshuffle(n,ls) (inshuffle)

    // if(expected.equals(result))
    //     println("Test case successful")
    // else
    //     println("Test case failed")
}

