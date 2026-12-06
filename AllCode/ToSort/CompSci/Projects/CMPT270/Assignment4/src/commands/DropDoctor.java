//Corbin Knipfel, crk909, 11232884

package commands;
import containers.DoctorMapAccess;
import containers.PatientMapAccess;
import entities.Doctor;
import entities.Patient;
import java.util.TreeMap;

/**
 * Drops association between a patient and a doctor
 */
public class DropDoctor extends CommandStatus{

    /**
     * The key-value mapping for Doctors
     */
    private TreeMap<String, Doctor> doctors;

    /**
     * The key-value mapping for Patients
     */
    private TreeMap<Integer, Patient> patients;

    /**
     * Constructor. Just resets the errorMessage and successful variables using CommandStatus
     */
    public DropDoctor(){
    }

    /**
     * Drops the association between a Patient and a Doctor
     * @param name String name of the Doctor
     * @param healthNumber Integer of the health card number of the Patient
     */
    public void dropAssociation(String name, int healthNumber){
        doctors = DoctorMapAccess.dictionary();
        patients = PatientMapAccess.dictionary();

        Patient p = patients.get(healthNumber);
        if (p == null) { //If no matching patient found
            errorMessage = "There is no patient with health number given: " + healthNumber;
            throw new RuntimeException(errorMessage);
        }
        Doctor d = doctors.get(name);
        if (d == null) { //If no matching doctor found
            errorMessage = "There is no doctor with name given: " + name;
            throw new RuntimeException(errorMessage);
        }
        int pHealthNumber = p.getHealthNumber();
        if (!d.hasPatient(pHealthNumber)) { //If doctor was not previously associated with the patient
            errorMessage = "This doctor is not associated with this patient.";
            throw new RuntimeException(errorMessage);
        }
        if (!p.hasDoctor(name)){ //If Patient not associated with doctor
            errorMessage = "This doctor and this patient are incorrectly associated, as the doctor had the patient but the patient did not have the doctor";
            throw new RuntimeException(errorMessage);
        }
        //Performs removal of association
        p.removeDoctor(name);
        d.removePatient(healthNumber);
        successful = true;
    }
}
