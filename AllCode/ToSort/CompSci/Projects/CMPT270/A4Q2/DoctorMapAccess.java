//Corbin Knipfel, crk909, 11232884

package containers;
import java.util.TreeMap;
import entities.Doctor;

/**
 * Singleton Class for container of Doctors
 */
public class DoctorMapAccess {
    /**
     * The key-value mapping for Doctors
     */
    private static TreeMap<String, Doctor>  docDictionary = null;

    /**
     * Contructor method. Only called if the Doctor TreeMap does not exist yet
     */
    private DoctorMapAccess(){
        docDictionary = new TreeMap<String, Doctor>();
    }

    /**
     * Accessor for the Doctor container for the system
     * @return TreeMap containing the Doctors of the system
     */
    public static TreeMap<String, Doctor> dictionary(){
        if(docDictionary == null){ //Instantiates the doctor Map before returning
            new DoctorMapAccess();
            return docDictionary;
        }
        else{
            return docDictionary;
        }
    }
}
