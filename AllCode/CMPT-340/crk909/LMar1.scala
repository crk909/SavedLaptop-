object LMar1{
    //Map is a built in function. Using digMap from the assignment:

    

    def parents(p: String): Option[(String,String)] = {
        royalParent.get(p) match{  //Must use get, since it returns an option instead of a possible Error
            case None => None;
            case Some((_, fa, mo)) => {
                if (fa.isEmpty || ma.isEmpty) None 
                else Some((fa,mo))
        
            }    
        }
    }

    // list.foldRight(z)(f)

    //Now can implement brothers using this
    //If parentage information available, but no brothers, return Some(Nil)
    //If parentage unavailable, return None
    def brothers(p: String): Option[List[String]] = {
        if(parents(p).isEmpty) None
        else {
            Some(royalParent.keys.toList.foldRight(Nil: List[String])((h,t) =>
                if((royalParent apply h)._1 == "m" &&
                parents(h).isDefined && h != p &&
                parent(h) == parents(p)) h :: t 
                else t
                )
            )
        }
    }
        //Check all keys one by one in form of a list




    def main(args: Array[String]) = {
        val digMap = Map(0 => "zero", 1 => "one") // and so on
        // digMap.keys will output
        Set(0,1,2,3,4,5,6,7,8,9)

        digMap.getKey

        digMap.apply(key)
        //Returns the value associated with the key if it exists, exception occurs otherwise

    }
}
