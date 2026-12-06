//Corbin Knipfel, crk909, 11232884, CMPT 270
import java.util.Scanner;

/**
 * Scans the user input and does not pass until they enter a number between 1 and 100, inclusive
 */

public class NumberGuesser {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int guess = 50;
        do {
            System.out.println("Guess a number between 1 and 100!");
            guess = in.nextInt();
            if (guess > 100){
                System.out.println("That number is too high!");
            }
            else if (guess < 1){
                System.out.println("That number is too low!");
            }
        } while (guess < 1 || guess > 100);
        System.out.println("That was a valid guess!");
    }
}
