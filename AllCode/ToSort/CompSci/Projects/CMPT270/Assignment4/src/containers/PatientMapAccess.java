//Corbin Knipfel, crk909, 11232884

package containers;
import entities.Patient;
import java.util.TreeMap;


/**
 * A singleton class for the Patients Container
 * This stops the system from accidentally creating a second list of Patients
 */
public class PatientMapAccess {
    /**
     * The key-value mapping of Patients
     */
    private static TreeMap<Integer, Patient> patientDictionary;

    /**
     * Creates the instance of the Patient map
     */
    private PatientMapAccess(){
        patientDictionary = new TreeMap<Integer, Patient>();
    }

    /**
     * Gives access to single instance of the Patient map
     * If not yet instantiated, calls constructor
     * @return TreeMap of Patients
     */
    public static TreeMap<Integer, Patient> dictionary(){
        if (patientDictionary == null){
            new PatientMapAccess();
            return patientDictionary;
        }
        else{
            return patientDictionary;
        }
    }
}
