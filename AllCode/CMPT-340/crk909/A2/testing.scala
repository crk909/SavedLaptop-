object testing {

    // def foo[A,B] (as: List[A]) (f: A => A) : B = {
    //     as match {
    //         case _ => 
    //     }
    // }

    

    def main(args: Array[String]):Unit = {
        
        // foo(List(1, 2, 3))(x => x)


        val foo = {
            def go(a0: Int, a1: Int): Stream[Int] =
                a0 #:: go(a1, a0+a1)
            go(0, 1)
        }

    }

}