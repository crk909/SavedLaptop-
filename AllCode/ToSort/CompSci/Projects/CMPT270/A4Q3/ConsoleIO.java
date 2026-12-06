//Corbin Knipfel, crk909, 11232884

package userInterfaces;
import java.util.Scanner;

/**
 * User interaction Class for running HospitalSystem
 * All prompts will be given as console output, and input will also be in the console, being read by Scanners
 */
public class ConsoleIO implements InputOutputInterface {

    /**
     * Constructor class. Only used to specify that input/output commands should use this classes methods
     */
    public ConsoleIO(){
    }

    /**
     * Outputs the prompt to the console and reads from it once the user inputs something
     *
     * @param prompt the string to be displayed as a prompt
     * @return The string input by the user
     */
    public String readString(String prompt){
        Scanner reader = new Scanner(System.in);
        System.out.println(prompt);
        return reader.nextLine();
    }

    /**
     * Outputs the prompt to the console and reads from it once the user inputs a response
     *
     * @param prompt the string to be displayed as a prompt
     * @return The int input by the user
     */
    public int readInt(String prompt){
        Scanner reader = new Scanner(System.in);
        System.out.println(prompt);
        return reader.nextInt();
    }

    /**
     * Displays all options to to console and then reads their input
     *
     * @param options an array with the options that are presented to the user
     * @return int that is the number the user entered
     */
    public int readChoice(String[] options){
        Scanner reader = new Scanner(System.in);
        System.out.println("Please select an operation to do");
        int num = 1;
        for (String option : options){
            System.out.println(num + ": " + option);
            num++;
        }
        return reader.nextInt();
    }

    /**
     * Displays the users input to the console
     *
     * @param outString the string whose value is to be displayed
     */
    public void outputString(String outString){
        System.out.println(outString);
    }
}
