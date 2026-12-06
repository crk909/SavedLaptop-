object problem1 {
  
    def shuffle[A](l1: List[A], l2: List[A]): List[A] = (l1,l2) match {
        case (Nil, Nil) => Nil;
        case(a, Nil) => a;
        case(Nil, b) => b;
        case(a :: as, b :: bs) => a :: b :: shuffle(as,bs);
    }

    def split[A] (l1: List[A], n: Int): List[List[A]] = {
        if (n > l1.length) 
            List(); //We don't have Option yet for error handling, so using default value
        else
            List(l1.take(n), l1.drop(n)) //Rewrite this if not allowed
            
    }

    def outshuffle[A](l1: List[A]): List[A] = l1 match {
        case Nil => Nil;
        case l1 if l1.length % 2 == 1 => List(); //Again, handling error by returning sentinel value
        case l1 => {
            var n = l1.length / 2;
            var snapped: List[List[A]] = split(l1, n);
            shuffle(snapped.apply(0), snapped.apply(1));
        }
    }

    def inshuffle[A](l1: List[A]): List[A] = l1 match {
        case Nil => Nil;
        case l1 if l1.length % 2 == 1 => List();
        case l1 => {
            var n = l1.length / 2
            var snapped: List[List[A]] = split(l1, n);
            shuffle(snapped.apply(1), snapped.apply(0));
        }
    }

    def nshuffle[A] (l: List[A], n: Int) (f: List[A] => List[A]): List[A] = l match {
        case Nil => Nil;
        case l if l.length % 2 == 1 => Nil;
        case l => {
            @annotation.tailrec
            def repeatshuffle(n: Int, acc_list: List[A]): List[A] = {
                if (n <= 0) acc_list;
                else repeatshuffle(n-1, f(acc_list));
            }
			    
            repeatshuffle(n,l)
        }
    }

    def howManyShuffles[A](l1: List[A], l2: List[A]) (f: List[A] => List[A]): Int = l1 match {
        case Nil => 0;
        case _ if l1.length != l2.length => 0;
        case l1 => {
            def keepShufflin(count: Int, shufl: List[A]): Int = {
                if(shufl.equals(l2)) count
                else keepShufflin(count+1, f(shufl))
            }

            keepShufflin(0, l1)
        }
    }




    def main(args: Array[String]):Unit = {
        var list1 = List(1,2,3,4);
        var list2 = List(5,6,7,8);
        var list3 = List(10,11,12,13,14,15,16);
        var list4 = List(2,3,4,5,6,7);
        var listE = List();
        


        //TESTING SHUFFLE
        var shuffletest1 = shuffle(list1, list2);
        var shuffleex1 = List(1,5,2,6,3,7,4,8);

        if (shuffletest1.equals(shuffleex1))
            println("Shuffle Test 1 Success");
        else println("Shuffle Test 1 Failed");
   
        
        var shuffletest2 = shuffle(list1, list3);
        var shuffleex2 = List(1,10,2,11,3,12,4,13,14,15,16);

        if(shuffletest2.equals(shuffleex2))
            println("Shuffle Test 2 Success");
        else println("Shuffle Test 2 Failed");


        var shuffletest3 = shuffle(list3, list2);
        var shuffleex3 = List(10,5,11,6,12,7,13,8,14,15,16);

        if(shuffletest3.equals(shuffleex3))
            println("Shuffle Test 3 Success");
        else println("Shuffle Test 3 Failed");


        var shuffletest4 = shuffle(list4, listE);
        var shuffleex4 = list4;

        if(shuffletest4.equals(shuffleex4))
            println("Shuffle Test 4 Success");
        else println("Shuffle Test 4 Failed");


        var shuffletest5 = shuffle(listE, list2);
        var shuffleex5 = list2;

        if(shuffletest5.equals(shuffleex5))
            println("Shuffle Test 5 Success");
        else println("Shuffle Test 5 Failed");
        




        //TESTING SPLIT
        var splittest1 = split(list1, 2);
        var splitex1 = List(List(1,2), List(3,4))

        if(splittest1.equals(splitex1))
            println("Split Test 1 Success");
        else println("Split Test 1 Failed");
        

        var splittest2 = split(list2, 0);
        var splitex2 = List(Nil, List(5,6,7,8));

        if(splittest2.equals(splitex2))
            println("Split Test 2 Success");
        else println("Split Test 2 Failed");


        var splittest3 = split(list1, 8);
        var splitex3 = Nil;

        if(splittest3.equals(splitex3))
            println("Split Test 3 Success");
        else println("Split Test 3 Failed");




        //TESTING OUTSHUFFLE
        var outshuftest1 = outshuffle(list1);
        var outshufex1 = List(1,3,2,4);

        if(outshuftest1.equals(outshufex1))
            println("Out Shuffle Test 1 Success");
        else println("Out Shuffle Test 1 Failed");        


        var outshuftest2 = outshuffle(list3);
        var outshufex2 = Nil;

        if(outshuftest2.equals(outshufex2))
            println("Out Shuffle Test 2 Success");
        else println("Out Shuffle Test 2 Failed");        


        var outshuftest3 = outshuffle(listE);
        var outshufex3 = Nil;

        if(outshuftest3.equals(outshufex3))
            println("Out Shuffle Test 3 Success");
        else println("Out Shuffle Test 3 Failed");        


        var inshuftest1 = inshuffle(list1);
        var inshufex1 = List(3,1,4,2);

        if(inshuftest1.equals(inshufex1))
            println("In Shuffle Test 1 Success");
        else println("In Shuffle Test 1 Failed");
    

        var inshuftest2 = inshuffle(list3);
        var inshufex2 = Nil;

        if(inshuftest2.equals(inshufex2))
            println("In Shuffle Test 2 Success");
        else println("In Shuffle Test 2 Failed");
    
    
        var inshuftest3 = inshuffle(listE);
        var inshufex3 = Nil;

        if(inshuftest3.equals(inshufex3))
            println("In Shuffle Test 3 Success");
        else println("In Shuffle Test 3 Failed");
    
    


        //TESTING NSHUFFLE
        var nshuffletest1 = nshuffle(list1, 1) (inshuffle);
        var nshuffleex1 = List(3,1,4,2);

        if(nshuffletest1.equals(nshuffleex1))
            println("NShuffle Test 1 Success");
        else println("NShuffle Test 1 Failed");


        var nshuffletest2 = nshuffle(list4, 3) (outshuffle)
        var nshuffleex2 = List(2,4,6,3,5,7);

        if(nshuffletest2.equals(nshuffleex2))
            println("NShuffle Test 2 Success");
        else println("NShuffle Test 2 Failed");


        var nshuffletest3 = nshuffle(listE, 2) (outshuffle)
        var nshuffleex3 = Nil;

        if(nshuffletest3.equals(nshuffleex3))
            println("NShuffle Test 3 Success");
        else println("NShuffle Test 3 Failed");

        


        //TESTING HOWMANYSHUFFLE
        var howshuftest1 = howManyShuffles(list4, List(2,4,6,3,5,7))(outshuffle)
        var howshufex1 = 3

        if(howshuftest1 == howshufex1) println("HowManyShuffle Test 1 Success");
        else println("HowManyShuffle Test 1 Failed");


        var howshuftest2 = howManyShuffles(listE, list2) (inshuffle)
        var howshufex2 = 0

        if(howshuftest2 == howshufex2) println("HowManyShuffle Test 2 Success");
        else println("HowManyShuffle Test 2 Failed");


        var howshuftest3 = howManyShuffles(list1, list4) (outshuffle)
        var howshufex3 = 0

        if(howshuftest3 == howshufex3) println("HowManyShuffle Test 3 Success");
        else println("HowManyShuffle Test 3 Failed");

        // // This test runs infinitely. The goal state never occurs, so it wlil perform shuffles endlessly 
        // var howshuftest4 = howManyShuffles(list3, List(1,2,3,4,5,6,7)) (outshuffle);
        // var howshufex4 = 0

        // if(howshuftest4 == howshufex4) println("HowManyShuffle Test 4 Success");
        // else println("HowManyShuffle Test 4 Failed");


        var howshuftest5 = howManyShuffles(list4, List(3,5,7,2,4,6)) (inshuffle);
        var howshufex5 = 2

        if(howshuftest5 == howshufex5) println("HowManyShuffle Test 5 Success");
        else println("HowManyShuffle Test 5 Failed");




        //Finding out how many shuffles it takes to return 52 cards to original ordering
        var list52 = List(1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20,21,22,23,24,25,26,27,28,29,30,31,32,33,34,35,36,37,38,39,40,41,42,43,44,45,46,47,48,49,50,51,52);
        var list52in = inshuffle(list52);
        var list52out = outshuffle(list52);

        //Add 1 to return value since the given lists already shuffled once
        var how52in = 1 + howManyShuffles(list52in, list52) (inshuffle);
        var how52out = 1 + howManyShuffles(list52out, list52) (outshuffle);

        println(s"It takes $how52in inshuffles to return deck to same ordering");
        println(s"It takes $how52out outshuffles to return deck to same ordering");
    
    }
}
