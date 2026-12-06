//Corbin Knipfel, crk909, 11232884, CMPT 270

/**
 * Counts the amount of capitals in the given string
 */

public class CapitalsCounter {
    String name = "Bob";
    public static void main(String[] args){
        String testInput = "IHaveFiveCapitalLetters";
        int result = countCaps(testInput);
        if (result == 5){
            System.out.println(":)");
        }
        else{
            System.out.println(":(");
        }
    }

    /**
     * Counts the amount of capital letters in the given string
     * @param s: A string to have it's capital letters counted
     * @return An int that signifies how many capital letters were in the given input String
     */
    private static int countCaps(String s){
        int count = 0;
        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            if (Character.isUpperCase(c)) {
                count ++;
            }
        }
        return count;
    }
}
