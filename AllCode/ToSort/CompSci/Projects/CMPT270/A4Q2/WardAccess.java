//Corbin Knipfel, crk909, 11232884

package containers;
import entities.Ward;


/**
 * Singleton class that prevents multiple wards from accidentally being created
 */
public class WardAccess {

    /**
     * The Ward to be used by the system
     */
    private static Ward ward;

    /**
     * Constructor. Does not do anything and should never be called
     */
    private WardAccess(){
    }

    /**
     * Initializes the ward to be used in the system
     * @param name Name of the ward
     * @param minBedLabel First bed in the ward
     * @param maxBedLabel Last bed in the ward
     */
    public static void initialize(String name, int minBedLabel, int maxBedLabel){
        if (ward != null){ //Throws error if ward already exists, since only 1 ward can exist
            throw new RuntimeException("Cannot create new ward, as the ward already exists");
        }
        ward = new Ward(name, minBedLabel, maxBedLabel);
    }

    /**
     * Accessor method for the ward
     * @return The ward for the system
     */
    public static Ward ward(){
        if (ward == null){ //Returns error in the case that no ward exists
            throw new RuntimeException("The ward has not been created yet");
        }
        else{
            return ward;
        }
    }

}
