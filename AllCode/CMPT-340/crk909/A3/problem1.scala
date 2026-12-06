object problem1 {
    val royalParent = Map(
        "George" -> ("m", "William", "Catherine"),
        "Charlotte" -> ("f", "William", "Catherine"),
        "Louis" -> ("m", "William", "Catherine"), 
        "Archie" -> ("m", "Harry", "Meghan"),  
        "Lilibet" -> ("f", "Harry", "Meghan"), 
        "Savannah" -> ("f", "Autumn", "Peter"), 
        "Isla" -> ("f", "Autumn", "Peter"), 
        "Mia" -> ("f", "Zara", "Mike"), 
        "Lena" -> ("f", "Zara", "Mike"), 
        "Lucas" -> ("m", "Zara", "Mike"), 
        "Sienna" -> ("f", "Beatrice", "Edoardo"), 
        "August" -> ("m", "Eugenie", "Jack"), 
        "Beatrice" -> ("f", "Andrew", "Sarah"), 
        "Eugenie" -> ("f", "Andrew", "Sarah"), 
        "Louise" -> ("f", "Edward", "Sophie"), 
        "James" -> ("m", "Edward", "Sophie"), 
        "Peter" -> ("m", "Mark", "Anne"), 
        "Zara" -> ("f", "Mark", "Anne"), 
        "William" -> ("m", "Diana", "Charles"), 
        "Harry" -> ("m", "Diana", "Charles"), 
        "Charles" -> ("m", "Elizabeth", "Philip"), 
        "Anne" -> ("f", "Elizabeth", "Philip"), 
        "Andrew" -> ("m", "Elizabeth", "Philip"), 
        "Edward" -> ("m", "Elizabeth", "Philip"), 
        "Elizabeth" -> ("f", "", ""), 
        "Philip" -> ("m", "", ""), 
        "Diana" -> ("f", "", ""), 
        "Mark" -> ("m", "", ""), 
        "Sophie" -> ("f", "", ""),
        "Sarah" -> ("f", "", ""), 
        "Mike" -> ("m", "", ""), 
        "Autumn" -> ("f", "", ""), 
        "Meghan" -> ("f", "", ""), 
        "Catherine" -> ("f", "", ""), 
        "Timothy" -> ("m", "", ""), 
        "Jack" -> ("m", "", ""), 
        "Camilla" -> ("f", "", ""), 
        "Edoardo" -> ("m", "", "")
    )
    def areEquivLists[A] (l1: Option[List[A]], l2: Option[List[A]]): Boolean = (l1,l2) match {
        case (None, None) => true;
        case (_, None) => false;
        case (None, _) => false;
        case (a, b) => a.get.toSet.equals(b.get.toSet);
    }

    def areParents(child: String, parent1: String, parent2: String): Boolean = {
        val (_, fa, mo) = royalParent.apply(child)
        ((fa == parent1 && mo == parent2 )||(fa == parent2 && mo == parent1))
    }


    def children(parent1: String, parent2: String): Option[List[String]] = {
        val childList: List[String] = royalParent.keys.toList.foldRight(Nil: List[String])((h, t) =>
            if(areParents(h, parent1, parent2)) h :: t
            else t
            );
        if (childList.isEmpty) None else Some(childList);
    }
    
    def grandparents(p: String): Option[List[String]] = {
        royalParent.get(p) match{
            case None => None;
            case Some((_, fa, mo)) => {
                if (fa.isEmpty() || mo.isEmpty()) None
                else {
                    val (g1, ff, fm) = royalParent.apply(fa);
                    val (g2, mf, mm) = royalParent.apply(mo);
                    val grandList: List[String] = List(ff, fm, mf, mm).filter(!_.isEmpty)
                    if (grandList.isEmpty) None;
                    else Some(grandList);
                }
            }
        }
    }

    // Initial implementation (If I haven't deleted by hand-in ignore)
    // def sistersv1(p: String): Option[List[String]] = { //Refactor to use areparents
    //     if(royalParent.get(p) == None || royalParent.apply(p)._2.isEmpty() || royalParent.apply(p)._3.isEmpty()) None;
    //     else{
    //         val (_, fa, mo) = royalParent.apply(p);
    //         Some(royalParent.keys.toList.foldRight(Nil: List[String])((h,t) =>
    //             if((royalParent.apply(h))._1 == "f" && 
    //             ((royalParent.apply(h))._2 == fa || (royalParent.apply(h))._2 == mo) &&
    //             ((royalParent.apply(h))._3 == fa || (royalParent.apply(h))._3 == mo) &&
    //             h != p) h :: t
    //             else t
    //             )
    //         )
    //     }
    // } 

    def sisters(p: String): Option[List[String]] = { //Refactor to use areparents
        if(royalParent.get(p) == None || royalParent.apply(p)._2.isEmpty() || royalParent.apply(p)._3.isEmpty()) None;
        else{
            val (_, fa, mo) = royalParent.apply(p);
            if (children(fa, mo) == None) None
            else Some(children(fa, mo).get.filter(x => x != p && ((royalParent.apply(x))._1 == "f")) )
        }
    }


    def firstCousins(p: String): Option[List[String]] = {
        if (royalParent.get(p) == None || royalParent.apply(p)._2.isEmpty() || royalParent.apply(p)._3.isEmpty() || grandparents(p) == None) None;
        else{
            val (_, fa, mo) = royalParent.apply(p);
            Some(royalParent.keys.toList.foldRight(Nil: List[String])((h, t) =>
                if(areEquivLists(grandparents(h), grandparents(p)) &&
                (royalParent.apply(h))._2 != fa &&
                (royalParent.apply(h))._3 != fa &&
                h != p) h :: t
                else t
                ) 
            )
        }
    }
    
    //This is a helper function for finding the husband of a childs Aunt, if they exist
    def husband(p: String): String = {
            val h = royalParent.keys.toList.filter(x => (royalParent.apply(x))._2 == p || (royalParent.apply(x))._3 == p).head
            val (_, p1, p2) = royalParent.apply(h)
            if (p1 == p) p2
            else p1
    }
    

    def uncles(p: String): Option[List[String]] = {
        if (royalParent.get(p) == None || grandparents(p) == None) None
        else {
            val (_, fa, mo) = royalParent.apply(p)
            Some(grandparents(p).flatMap(x => children(x(0), x(1))).get.foldRight(Nil: List[String])
                ((h, t) => if (h == fa || h == mo) t
                else if((royalParent.apply(h))._1 == "m") h :: t
                else husband(h) :: t //Instead find this persons husband    => husband(h) :: t
                )
            )
        }
    }
    
    
    
    def main(args: Array[String]):Unit = {
        
        //Testing children
        val childTest1 = children("Andrew","Sarah");
        val childExpected1 = Some(List("Beatrice","Eugenie"));
        if (areEquivLists(childTest1, childExpected1)) println("Child Test 1 Passed")
        else println("Child Test 1 Failed");

        val childTest2 = children("Elizabeth", "Philip");
        val childExpected2 = Some(List("Charles", "Anne", "Andrew", "Edward"));
        if (areEquivLists(childTest2, childExpected2)) println("Child Test 2 Passed")
        else println("Child Test 2 Failed");
    
        val childTest3 = children("James", "Jane");
        val childExpected3 = None;
        if(areEquivLists(childTest3, childExpected3)) println("Child Test 3 Passed");
        else println("Child Test 3 Failed");

        val childTest4 = children("Mark", "Sophie");
        val childExpected4 = None;
        if(areEquivLists(childTest4, childExpected4)) println("Child Test 4 Passed");
        else println("Child Test 4 Failed");


        //Testing grandparents()
        val grandTest1 = grandparents("Louis");
        val grandExpected1 = Some(List("Diana", "Charles"));
        if(areEquivLists(grandTest1, grandExpected1)) println("Grand Test 1 Passed");
        else println("Grand Test 1 Failed");

        val grandTest2 = grandparents("August");
        val grandExpected2 = Some(List("Sarah", "Andrew"));
        if(areEquivLists(grandTest2, grandExpected2)) println("Grand Test 2 Passed");
        else println("Grand Test 2 Failed");

        val grandTest3 = grandparents("Anne");
        val grandExpected3 = None;
        if(areEquivLists(grandTest3, grandExpected3)) println("Grand Test 3 Passed");
        else println("Grand Test 3 Failed");

        val grandTest4 = grandparents("Gary");
        val grandExpected4 = None;
        if(areEquivLists(grandTest4, grandExpected4)) println("Grand Test 4 Passed");
        else println("Grand Test 4 Failed");

        val grandTest5 = grandparents("Autumn");
        val grandExpected5 = None;
        if(areEquivLists(grandTest5, grandExpected5)) println("Grand Test 5 Passed");
        else println("Grand Test 5 Failed");

        val grandTest6 = grandparents("Beatrice");
        val grandExpected6 = Some(List("Elizabeth", "Philip"));
        if(areEquivLists(grandTest6, grandExpected6)) println("Grand Test 6 Passed");
        else println("Grand Test 6 Failed");


        //Testing sisters
        val sisTest1 = sisters("Archie");
        val sisExpected1 = Some(List("Lilibet"));
        if(areEquivLists(sisTest1, sisExpected1)) println("Sister Test 1 Passed");
        else println("Sister Test 1 Failed");

        val sisTest2 = sisters("Lucas");
        val sisExpected2 = Some(List("Lena", "Mia"));
        if(areEquivLists(sisTest2, sisExpected2)) println("Sister Test 2 Passed");
        else println("Sister Test 2 Failed");

        val sisTest3 = sisters("Zara");
        val sisExpected3 = Some(Nil);
        if(areEquivLists(sisTest3, sisExpected3)) println("Sister Test 3 Passed");
        else println("Sister Test 3 Failed");

        val sisTest4 = sisters("Mark");
        val sisExpected4 = None;
        if(areEquivLists(sisTest4, sisExpected4)) println("Sister Test 4 Passed");
        else println("Sister Test 4 Failed");

        
        //Test Cousins 
        val cousinTest1 = firstCousins("Savannah");
        val cousinExpected1 = Some(List("Mia", "Lena", "Lucas"));
        if(areEquivLists(cousinTest1, cousinExpected1)) println("Cousin Test 1 Passed");
        else println("Cousin Test 1 Failed");
        
        val cousinTest2 = firstCousins("August");
        val cousinExpected2 = Some(List("Sienna"));
        if(areEquivLists(cousinTest2, cousinExpected2)) println("Cousin Test 2 Passed");
        else println("Cousin Test 2 Failed");

        val cousinTest3 = firstCousins("James");
        val cousinExpected3 = Some(List("Beatrice", "Eugenie", "Zara", "Peter", "William", "Harry"));
        if(areEquivLists(cousinTest3, cousinExpected3)) println("Cousin Test 3 Passed");
        else println("Cousin Test 3 Failed");
        
        val cousinTest4 = firstCousins("Charles");
        val cousinExpected4 = None;
        if(areEquivLists(cousinTest4, cousinExpected4)) println("Cousin Test 4 Passed");
        else println("Cousin Test 4 Failed");
        
        val cousinTest5 = firstCousins("Diana");
        val cousinExpected5 = None;
        if(areEquivLists(cousinTest5, cousinExpected5)) println("Cousin Test 5 Passed");
        else println("Cousin Test 5 Failed");
        

        //Testing Uncles
        val uncleTest1 = uncles("George");
        val uncleExpected1 = Some(List("Harry"));
        if(areEquivLists(uncleTest1, uncleExpected1)) println("Uncle Test 1 Passed");
        else println("Uncle Test 1 Failed");
        

        val uncleTest2 = uncles("Harry");
        val uncleExpected2 = Some(List("Andrew", "Edward", "Mark"));
        if(areEquivLists(uncleTest2, uncleExpected2)) println("Uncle Test 2 Passed");
        else println("Uncle Test 2 Failed");
        
        val uncleTest3 = uncles("Sienna");
        val uncleExpected3 = Some(List("Jack"));
        if(areEquivLists(uncleTest3, uncleExpected3)) println("Uncle Test 3 Passed");
        else println("Uncle Test 3 Failed");
        
        val uncleTest4 = uncles("Andrew");
        val uncleExpected4 = None;
        if(areEquivLists(uncleTest4, uncleExpected4)) println("Uncle Test 4 Passed");
        else println("Uncle Test 4 Failed");
        
        val uncleTest5 = uncles("Mike");
        val uncleExpected5 = None;
        if(areEquivLists(uncleTest5, uncleExpected5)) println("Uncle Test 5 Passed");
        else println("Uncle Test 5 Failed");
        
        val uncleTest6 = uncles("Greg");
        val uncleExpected6 = None;
        if(areEquivLists(uncleTest6, uncleExpected6)) println("Uncle Test 6 Passed");
        else println("Uncle Test 6 Failed");
    }
}
