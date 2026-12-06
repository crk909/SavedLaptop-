//Corbin Knipfel, crk909, 11232884, CMPT 270
import java.util.Scanner;

/**
 * Greets the user and then calls them by the username they enter
 */

public class Greeter {
    public static void main(String[] args){
        String username = introductions("Welcome to my Java program!");
        System.out.println("got username " + username);
    }

    /**
     * Greets the user and reads their input as their username
     * @param greeting: A String that is a welcoming phrase to be printed to the console
     * @return A string that is the input the user gave when asked for their name
     */
    private static String introductions(String greeting) {
        Scanner in = new Scanner(System.in);
        System.out.println(greeting);
        System.out.println("What is your name?");
        String name = in.nextLine();
        //System.out.println("Hello, " + name);
        return name;
    }
}
