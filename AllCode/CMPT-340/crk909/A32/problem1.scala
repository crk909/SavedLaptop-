object problem1 {

    def unfold[A, S](z: S)(f: S => Option[(A, S)]): LazyList[A] =  f(z) match {
        case Some((h, s)) => h #:: unfold(s)(f)
        case None => LazyList()
    }


    //Returns a list of triples of Ints, (a,b,c) where a^2 + b^2 = c^2
    def pyth(i: Int): List[Tuple] = {
        val myllist = unfold(i){case i if i > 0 => Some(i, i-1); case _ => None}
        (for {
            x <- myllist.toList
            y <- myllist.toList
            z <- myllist.toList
            } yield (x,y,z)
        ).filter((x,y,z) => x*x + y*y == z*z)
    }



    def main(args: Array[String]) = {
        println("Testing pyth:")
        println(s"pyth(10) -> ${pyth(10)}")
        println(s"pyth(5) -> ${pyth(5)}")
        println(s"pyth(15) -> ${pyth(15)}")
        println(s"pyth(25) -> ${pyth(25)}")
        
    }
}

