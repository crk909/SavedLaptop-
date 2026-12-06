//Corbin Knipfel, crk909, 11232884

package commands;
import java.util.TreeMap;
import entities.Doctor;
import containers.DoctorMapAccess;
import entities.Surgeon;

/**
 * Class to execute function of creating a new doctor
 * Also checks for validity of inputs
 */
public class NewDoctor extends commands.CommandStatus {

    /**
     * The key-value mapping of Doctors
     */
    private TreeMap<String, Doctor> doctors;

    /**
     * Constructor. Just resets the errorMessage and successful variables using CommandStatus
     */
    public NewDoctor(){
    }

    /**
     * Creates and adds doctor to the Doctor Container
     * @param name String that is the name of the Doctor to be created
     * @param response String that should describe whether doctor is a surgeon
     */
    public void addDoctor(String name, String response){
        doctors = DoctorMapAccess.dictionary();
        Doctor newDoctor;
        if(doctors.containsKey(name)){ //Checking if the doctor already exists in the system
            errorMessage = "The name " + name + " is already given to a doctor, so they were not added.";
            throw new RuntimeException(errorMessage);
        }
        if (response.charAt(0) == 'y' || response.charAt(0) == 'Y'){
            newDoctor = new Surgeon(name);
        }
        else{
            newDoctor = new Doctor(name);
        }
        //Second check to make sure Doctor is not already in system
        Doctor sameCheck = doctors.get(name);
        if(sameCheck != null){
            errorMessage = "Doctor named" + name + " was already in list even though containsKey said it wasn't, so doctor not added to list";
            throw new RuntimeException(errorMessage);
        }
        //Add Doctor
        doctors.put(name, newDoctor);
        successful = true;
    }
}
