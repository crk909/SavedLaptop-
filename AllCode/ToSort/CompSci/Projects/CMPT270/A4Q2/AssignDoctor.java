//Corbin Knipfel, crk909, 11232884

package commands;
import containers.DoctorMapAccess;
import containers.PatientMapAccess;
import entities.Doctor;
import entities.Patient;
import java.util.TreeMap;

/**
 * Creates a Patient-Doctor association
 */
public class AssignDoctor extends CommandStatus {

    /**
     * The key-value mapping for doctors
     */
    private TreeMap<String, Doctor> doctors;

    /**
     * The key-value mapping for patients
     */
    private TreeMap<Integer, Patient> patients;

    /**
     * Constructor. Just resets the errorMessage and successful variables using CommandStatus
     */
    public AssignDoctor() {
    }

    /**
     * Checks validity of inputs and then creates Doctor Patient association
     * @param healthCard int that is the health card number of the Patient
     * @param name String that is the name of the Doctor
     */
    public void doctorPatientRelationship(int healthCard, String name){
        doctors = DoctorMapAccess.dictionary();
        patients = PatientMapAccess.dictionary();
        Patient p = patients.get(healthCard);
        if (p == null) { //If there is no matching Patient
            errorMessage = "There is no patient with the health number given: " + healthCard;
            throw new RuntimeException(errorMessage);
       }
        Doctor d = doctors.get(name);
        if (d == null) { //If there is no matching Doctor
            errorMessage = "There is no doctor with name given: " + name;
            throw new RuntimeException(errorMessage);
        }
        //Creates association
        p.addDoctor(d);
        d.addPatient(p);
        successful = true;
    }
}
