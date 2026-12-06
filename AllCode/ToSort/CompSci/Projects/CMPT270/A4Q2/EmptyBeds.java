//Corbin Knipfel, crk909, 11232884

package commands;
import containers.WardAccess;
import entities.Ward;
import java.util.LinkedList;

/**
 * Class to display the empty beds in the ward
 */
public class EmptyBeds extends CommandStatus {
    /**
     * The Ward being used in the system
     */
    private Ward ward = WardAccess.ward();

    /**
     * LinkedList to store the list of empty beds
     */
    private LinkedList<Integer> available;

    /**
     * Constructor. Just resets the errorMessage and successful variables using CommandStatus
     */
    public EmptyBeds(){
    }

    /**
     * Finds and displays the empty beds in the ward
     */
    public void displayEmptyBeds(){
        available = ward.availableBeds();
        if (available.size() == 0) { //Displays if there are no empty beds
            System.out.println("There are no empty beds in the ward");
        }
        else { //Displays list of empty beds if there are any
            String showBeds = "The following beds are currently unoccupied\n";
            for (int i : available){
                showBeds += i + ", ";
            }
            showBeds = showBeds.substring(0,showBeds.length()-2); //Removes final ", " from the string
            System.out.println(showBeds);
            successful = true;
        }
    }
}
