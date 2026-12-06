//Corbin Knipfel, crk909, 11232884

package userInterfaces;
import javax.swing.*;

/**
 * User interaction Class for running HospitalSystem
 * All prompts will be given as dialog boxes, and user input taken as choosing from a list or from typing into dialog boxes
 */
public class DialogIO extends AbstractDialogIO {

    /**
     * Constructor class. Only used to specify that input/output commands should use this classes methods
     */
    public DialogIO(){

    }

    /**
     * Creates a dialog box that will display a prompt and ask the user for input
     * If the user incorrectly inputs nothing, will tell them to try again and display again
     *
     * @param prompt the string to be displayed as a prompt
     * @return String that is the input given by the user
     */
    public String readString(String prompt){
        String userInput = "";
        int inputLength = userInput.length();
        while(inputLength == 0){ //Runs until a string other than empty string is given as input
            userInput = JOptionPane.showInputDialog(null, prompt, null);
            userInput = userInput.strip(); //Removes extra whitespace on either side of input
            inputLength = userInput.length();
            if (inputLength == 0){
                outputString("Input cannot be empty string or null. Please try again");
            }
        }
        return userInput;
    }

    /**
     * Creates a dialog box that will display a prompt and ask the user for an integer input
     * If the user did not enter an integer, make them try again
     *
     * @param prompt the string to be displayed as a prompt
     * @return int that the user input
     */
    public int readInt(String prompt){
        Integer target;
        while(true){
            String userInput = JOptionPane.showInputDialog(null, prompt, "");
            try{
                //Checks if the input is an integer
                target = Integer.parseInt(userInput);
                break;
            }
            catch(NumberFormatException e){
                outputString("This was not an integer input. Please try again");
            }
        }
        return target;
    }

    /**
     * Outputs the given prompt in a dialog bot
     *      *
     * @param outString the string whose value is to be displayed
     */
    public void outputString(String outString){
        JOptionPane.showMessageDialog(null, outString);
    }
}
