object labFeb15 {
    
    //Map is essentially the same as a dictionary in Python
    val royalParent = Map("George" -> ("m", "William", "Catherine"), "Charlotte" -> ("f", "William", "Catherine"), "Louis" -> ("m", "William", "Catherine"), "Archie" -> ("m", "Harry", "Meghan"),  "Lilibet" -> ("f", "Harry", "Meghan"), "Savannah" -> ("f", "Autumn", "Peter"), "Isla" -> ("f", "Autumn", "Peter"), "Mia" -> ("f", "Zara", "Mike"), "Lena" -> ("f", "Zara", "Mike"), "Lucas" -> ("m", "Zara", "Mike"), "Sienna" -> ("f", "Beatrice", "Edoardo"), "August" -> ("m", "Eugenie", "Jack"), "Beatrice" -> ("f", "Andrew", "Sarah"), "Eugenie" -> ("f", "Andrew", "Sarah"), "Louise" -> ("f", "Edward", "Sophie"), "James" -> ("m", "Edward", "Sophie"), "Peter" -> ("m", "Mark", "Anne"), "Zara" -> ("f", "Mark", "Anne"), "William" -> ("m", "Diana", "Charles"), "Harry" -> ("m", "Diana", "Charles"), "Charles" -> ("m", "Elizabeth", "Philip"), "Anne" -> ("f", "Elizabeth", "Philip"), "Andrew" -> ("m", "Elizabeth", "Philip"), "Edward" -> ("m", "Elizabeth", "Philip"), "Elizabeth" -> ("f", "", ""), "Philip" -> ("m", "", ""), "Diana" -> ("f", "", ""), "Mark" -> ("m", "", ""), "Sophie" -> ("f", "", ""), "Sarah" -> ("f", "", ""), "Mike" -> ("m", "", ""), "Autumn" -> ("f", "", ""), "Meghan" -> ("f", "", ""), "Catherine" -> ("f", "", ""), "Timothy" -> ("m", "", ""), "Jack" -> ("m", "", ""), "Camilla" -> ("f", "", ""), "Edoardo" -> ("m", "", ""))
    
    
    //digMap.keys will return a list of the keys

    
    
    
    def main(args: Array[String]) = {
        val digMap = Map(
        0 -> "zero",
        1 -> "one", 
        2 -> "two", 
        3 -> "three", 
        4 -> "four", 
        5 -> "five", 
        6 -> "six", 
        7 -> "seven", 
        8 -> "eight", 
        9 -> "nine");
    
        //Print the set of keys. Will not be in order.
        println(digMap.keys);
    
        digMap.get(5) 
            // Returns the value found there in an Option. Will be None if the key does not exist

        digMap.apply(5)
            //NOT an option, will throw exception if request not in keys

        // To output all elemtents of digMap
        for (
            x <- digMap.values
        ) yield println(x); 
        //Again, this will not output in order. Sets are unordered

        //Iterating over all keys of digMap
        for(
            x <- digMap.keys
        ) yield println(x);

        //How to filter the output? Lets try only even keys
        for(
            x <- digMap.keys if (x % 2 == 0)
        ) yield println(x);


    }
}