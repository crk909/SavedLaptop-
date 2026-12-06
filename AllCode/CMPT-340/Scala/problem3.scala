// Corbin Knipfel, crk909, 11232884, CMPT 340

object problem3 {
    
    def luhnDouble(i: Int): Int = i match {
        case i if i < 5 => i.*(2);
        case i => (i * 2) - 9;
    }
    
    def altMap [A,B] (lf: List[A => B], lv: List[A]) : List[B] = (lf, lv) match{
        case (_, Nil) => Nil;
        case (Nil, _) => Nil;
        case (f :: g, h :: t) => {
            
             List(f(h)) ::: altMap(g ::: List(f), t)
        }
    }
    
    def luhn (i: List[Int]): Boolean = i match {
        case Nil => false;
        case i => {
            val multiplylist: List[Int => Int] = List(x => x, x => luhnDouble(x))
            sumints(altMap(multiplylist, reverseL(i))) % 10 == 0;
        }
    }
    
    def reverseL(l: List[Int]): List[Int] = l match{
        case Nil => Nil;
        case x :: xs => reverseL(xs) ::: List(x);
    }

    def sumints(i: List[Int]): Int = i match {
        case Nil => 0;
        case i :: is => i + sumints(is);
    }
    
    def main(args: Array[String]):Unit = {
        val luhnTest1 = luhnDouble(0);
        val luhnTest2 = luhnDouble(3);
        val luhnTest3 = luhnDouble(7);
        val luhnTest4 = luhnDouble(9);
        val luhnTest5 = luhnDouble(1);

        val luhnEx1 = 0;
        val luhnEx2 = 6;
        val luhnEx3 = 5;
        val luhnEx4 = 9;
        val luhnEx5 = 2;

        if(luhnTest1.equals(luhnEx1))
            println("LuhnDouble Test 1 Success");
        else println("LuhnDouble Test 1 Failed");

        if(luhnTest2.equals(luhnEx2))
            println("LuhnDouble Test 2 Success");
        else println("LuhnDouble Test 2 Failed");

        if(luhnTest3.equals(luhnEx3))
            println("LuhnDouble Test 3 Success");
        else println("LuhnDouble Test 3 Failed");

        if(luhnTest4.equals(luhnEx4))
            println("LuhnDouble Test 4 Success");
        else println("LuhnDouble Test 4 Failed");

        if(luhnTest5.equals(luhnEx5))
            println("LuhnDouble Test 5 Success");
        else println("LuhnDouble Test 5 Failed");


        //Testing altMap
        val funclist: List[Int => Int] = List(_ + 10, _ + 100)
        //Seems like you must be explicit with typedef of list of functions, or compiler refuses (_ + 10)
        val amtest1 = altMap(funclist, List(0,1,2,3,4));
        val amex1 = List(10, 101, 12, 103, 14);
        if (amex1.equals(amtest1)) println("AltMap Test 1 Success");
        else println("AltMap Test 1 Failed");


        val funclist2: List[Int => Boolean] = List(_ % 2 == 0, _ % 2 == 1);
        val amtest2 = altMap(funclist2, List(0,1,2,3,4));
        val amex2 = List(true, true, true, true, true);
        if (amex2.equals(amtest2)) println("AltMap Test 2 Success");
        else println("AltMap Test 2 Failed");

        
        val funclist3: List[Double => Double] = List(_ + 1.0);
        val amtest3 = altMap(funclist3, List(1.0,2.3,5.6,6.7,4.0));
        val amex3 = List(2.0, 3.3, 6.6, 7.7, 5.0);
        if (amex3.equals(amtest3)) println("AltMap Test 3 Success");
        else println("AltMap Test 3 Failed");

        //Formalize
        val tlist1 = List(1,2,3,4,5,6,7,7,8);
                        // 8 7 7 6 5 4 3 2 1
                        // 8 5 7 3 5 8 3 4 1 
                            // = 44
                            //Output SHOULD BE:   False
        if(!luhn(tlist1)) println("Luhn Test 1 Success");
        else println("Luhn Test 1 Failed");

        

        val tlist2 = List(1, 3, 1, 8, 0, 9, 5, 7, 6, 5);
                        // 5 6 7 5 9 0 8 1 3 1
                        // 5 3 7 1 9 0 8 2 3 2 = 40 
                            //Output SHOULD BE:    True
        if(luhn(tlist2)) println("Luhn Test 2 Success");
        else println("Luhn Test 2 Failed");
        
        val tlist3 = List(1,1,1,1,1,1,1,1,1,1,1);
                        //   1 2 1 2 1 2 1 2 1 2 1 = 16
                            // Output SHOULD BE: False
        if(!luhn(tlist1)) println("Luhn Test 3 Success");
        else println("Luhn Test 3 Failed");                 
              
    }
}
