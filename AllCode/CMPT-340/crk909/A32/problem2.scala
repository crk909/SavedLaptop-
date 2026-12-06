object problem2 {
  
    def unfold[A, S](z: S)(f: S => Option[(A, S)]): LazyList[A] =  f(z) match {
        case Some((h, s)) => h #:: unfold(s)(f)
        case None => LazyList()
    }
    
    def findFactors(i: Int): List[Int] = {
        unfold(i - 1){case i if i > 0 => Some(i, i-1); case _ => None}.filter(i % _ == 0).toList
    }

    def sumFactors(i: Int): Int = {
        findFactors(i).sum
    }

    def main(args: Array[String]) = {
  
    val perfecto = unfold(2){case i => Some(i, i + 2)}.filter(i => sumFactors(i) == i)
    
    println("\nTesting findFactors:")
    println(s"findFactors(1) -> ${findFactors(1)}")
    println(s"findFactors(6) -> ${findFactors(6)}")
    println(s"findFactors(25) -> ${findFactors(25)}")
    println(s"findFactors(100) -> ${findFactors(100)}")
    println(s"findFactors(496) -> ${findFactors(496)}")

    println("\nTesting sumFactors on perfect numbers")
    println(s"sumFactors(6) -> ${sumFactors(6)}")
    println(s"sumFactors(28) -> ${sumFactors(28)}")
    println(s"sumFactors(496) -> ${sumFactors(496)}")

    println("\nTesting sumFactors on non-perfects")
    println(s"sumFactors(5) -> ${sumFactors(5)}")
    println(s"sumFactors(25) -> ${sumFactors(25)}")
    println(s"sumFactors(100) -> ${sumFactors(100)}")
    println(s"sumFactors(146) -> ${sumFactors(146)}")

    println("Testing perfecto by taking first n and .toList")
    println(perfecto.take(1).toList)
    println(perfecto.take(2).toList)
    println(perfecto.take(3).toList)
    println(perfecto.take(4).toList)

    // println(perfecto.take(5).toList)
        //In theory this and higher numbers will be produced eventually, so it is infinite
        //I let this run for 30 minutes and it couldn't get the 5th number, so unless you're 
          //extremely patient it's for the best to leave this commented out :D

    

    }  
}
