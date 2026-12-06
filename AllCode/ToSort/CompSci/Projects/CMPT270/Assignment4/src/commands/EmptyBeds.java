//Corbin Knipfel, crk909, 11232884

package commands;
import containers.WardAccess;
import entities.Ward;
import userInterfaces.InputOutputInterface;

import java.util.LinkedList;

/**
 * Class to display the empty beds in the ward
 */
public class EmptyBeds extends CommandStatus {
    /**
     * The Ward being used in the system
     */
    private Ward ward;

    /**
     * LinkedList to store the list of empty beds
     */
    private LinkedList<Integer> available;

    /**
     * IO Interface to output to
     */
    private InputOutputInterface ioInterface;

    /**
     * Constructor. Just resets the errorMessage and successful variables using CommandStatus
     */
    public EmptyBeds(InputOutputInterface inter){
        ioInterface = inter;
    }

    /**
     * Finds and displays the empty beds in the ward
     */
    public void displayEmptyBeds(){
        ward = WardAccess.ward();
        available = ward.availableBeds();
        if (available.size() == 0) { //Displays if there are no empty beds
            ioInterface.outputString("There are no empty beds in the ward");
        }
        else { //Displays list of empty beds if there are any
            String showBeds = "The following beds are currently unoccupied\n";
            for (int i : available){
                showBeds += i + ", ";
            }
            showBeds = showBeds.substring(0,showBeds.length()-2); //Removes final ", " from the string
            ioInterface.outputString(showBeds);
            successful = true;
        }
    }
}
