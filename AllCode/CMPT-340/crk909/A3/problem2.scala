sealed trait Partial[+A,+B]{
    def map[C, A2 >: A] (f: B => C): Partial[A2, C] = this match{
        case Success(a) => Success(f(a));
        case Errors(e) => Errors(e);
        // case Errors(e) => Errors(e)
    }

    def flatMap[C, A2 >: A] (f: B => Partial[A2, C]): Partial[A2, C] = this match{
        // case Errors(e: Seq[Exception]) => Errors(e +: Seq(Exception("die")));
        case Errors(e) => Errors(e);
        case Success(a) => f(a);
        // case Errors(e) => Errors(e);
    }

    def getOrElse[C >: B] (default: => C): C = this match {
        case Errors(e) => default;
        case Success(a) => a;
    }

    def orElse[A2 >: A, C >: B] (default: => Partial[A2, C]): Partial[A2,C] = this match {
        case Errors(e) => default;
        case Success(a) => Success(a);
    }

    def map2[A2 >: A, C, D] (other: Partial[A2, C]) (f: (B,C) => D): Partial[A2, D] = (this, other) match{
        case (Errors(e), Errors(f)) => Errors(e ++ f)
        case (Errors(e), _) => Errors(e);
        case (_, Errors(f)) => Errors(f);
        case (Success(c), Success(d)) => Success(f(c,d));
    }

    




}
case class Errors[+A](get: Seq[A]) extends Partial[A,Nothing]
case class Success[+B](get: B) extends Partial[Nothing,B] 

object problem2{

    def traverse[A, B, C] (b: List[B]) (f: B => Partial[A, C]): Partial[A, List[C]] = b match {
        case Nil => Success(Nil);
        case h :: t => f(h).map2(traverse(t)(f)) (_ :: _); 
    }

    def Try[A](a: => A): Partial[Exception, A] = 
        try Success(a)
        catch{
            case e: Exception => Errors(Seq(e))
        }
    

    def main(args: Array[String]): Unit ={

        
    //Setting up variables for testing with
    val myp1: Partial[Exception, Int] = Success(3);
    val myp2: Partial[Exception, Int] = Errors(Seq(Exception("Int overflow")));
    val myp3: Partial[Exception, String] = Success("Party")
    
    
    //Testing map  
    val test1 = myp1.map(_ + 4);
    val ex1 = Success(7);
    if(test1 == ex1) println("Testing map with Success PASSED")
    else println("Testing map with Success FAILED");

    val test2 = myp2.map(_ + 4);
    val ex2 = myp2;
    if(test2 == ex2) println("Testing map with Error PASSED")
    else println("Testing map with Error FAILED");





    //Function for testing flatMap. Returns success(i^2) if positive int, error otherwise
    val flatfunc: Int => Partial[Exception, Int] = (i => i match {
        case i: Int if (i > 0) => Success(i * i);
        case _ => Errors(Seq(Exception("Must input positive int")))
    })

    //Testing flatMap
    val test3 = myp1.flatMap(flatfunc);
    val ex3 = Success(9);
    if(test3 == ex3) println("Testing flatMap with Success PASSED")
    else println("Testing flatMap with Success FAILED");

    val test4 = myp2.flatMap(flatfunc);
    val ex4 = myp2;
    if(test4 == ex4) println("Testing flatMap with Error PASSED")
    else println("Testing flatMap with Error FAILED")


    //Testing getOrElse
    val test5 = myp1.getOrElse(8);
    val ex5 = 3;
    if (test5 == ex5) println("Testing getOrElse on Success[Int] PASSED")
    else println("Testing getOrElse on Success[Int] FAILED");

    val test6 = myp2.getOrElse(8);
    val ex6 = 8;
    if (test6 == ex6) println("Testing getOrElse on Error PASSED")
    else println("Testing getOrElse on Error FAILED");
    
    val test7 = myp3.getOrElse("woop");
    val ex7 = "Party";
    if (test7 == ex7) println("Testing getOrElse on Success[String] PASSED")
    else println("Testing getOrElse on Success[String] FAILED");

    //Testing orElse
    val test8 = myp1.orElse(Success(21))
    val ex8 = Success(3) 
    if (test8 == ex8) println("Testing orElse on Success[Int] PASSED")
    else println("Testing orElse on Success[Int] FAILED");

    val test9 = myp2.orElse(Success(21))
    val ex9 = Success(21)
    if (test9 == ex9) println("Testing orElse on Error PASSED")
    else println("Testing orElse on Error FAILED");

    val test10 = myp3.orElse(Success("woop"))
    val ex10 = Success("Party")
    if (test10 == ex10) println("Testing orElse on Success[String] PASSED")
    else println("Testing orElse on Success[String] FAILED");

    //Another value for testing
    val myp4: Partial[Exception, Int] = Success(5)
    val myerr2: Partial[Exception, Int] = Errors(Seq(Exception("Div by 0")))

    //Testing map2
    
    val test11 = myp1.map2(myp2) (_ + _);
    val ex11 = myp2;
    if (test11 == ex11) println("Testing map2 on Success,Error PASSED")
    else println("Testing map2 on Success,Error FAILED")

    val test12 = myp2.map2(myp3) (_ + _);
    val ex12 = myp2;
    if (test12 == ex12) println("Testing map2 on Error,Success PASSED")
    else println("Testing map2 on Error,Success FAILED");

    val test13 = myp4.map2(myp1) (_ + _);
    val ex13 = Success(8);
    if (test13 == ex13) println("Testing map2 on Success,Success PASSED")
    else println("Testing map2 on Success,Success FAILED");
    

    val test14 = myp2.map2(myerr2) (_ + _);
    println("\nSeems that errors don't exactly match, so output to console")
    println("Testing map2 with Error,Error expected: Errors(Seq('int overflow','div by 0'))")
    println(s"Actual output: ${test14}\n")

    //Testing traverse
    val mylist1 = List(1,2,3,4,4,12,8);
    val mylist2 = List(1,3,5,2,23,0,1,2);
    

    val myp5: Partial[Exception, List[Int]] = traverse(mylist1)(i => i match {
        case i: Int if (i > 0) => Success(i * i);
        case _ => Errors(Seq(Exception("Must input positive int")))
    })
    val myp6: Partial[Exception, List[Int]] = traverse(mylist2)(i => i match {
        case i: Int if (i > 0) => Success(i * i);
        case _ => Errors(Seq(Exception("Must input positive int")))
    })

    val test15 = myp5;
    val ex15 = Success(List(1,4,9,16,16,144,64));
    if (test15 == ex15) println("Testing traverse on allowed inputs PASSED")
    else println("Testing traverse on allowed inputs FAILED")

    val test16 = myp6; 
    println("Testing traverse with bad input expected: Errors(Seq('Must input positive int'))")
    println(s"Actual output: ${test16}\n")

    //Testing Try
    val myp7 = Try(5/0)
    val myp8 = Try(8/4)

    val test17 = myp7;
    println("\nTesting Try with function that should cause Error expected: Errors(Seq('div by 0'))")
    println(s"Actual output: ${test17}\n")

    val test18 = myp8;
    val ex18 = Success(2);
    if (test18 == ex18) println("Testing Try with function that shouldn't output error PASSED")
    else println("Testing Try with function that shouldn't have error FAILED")

    }
}
