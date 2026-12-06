//Corbin Knipfel, crk909, 11232884

import java.util.*;

/**
 * THe model of a doctor object to be used in a Hospital System
 * Doctors have a name and a list of patients they are assigned to
 */
public class Doctor extends BasicDoctor {
    /**
     * List of Patients that the doctor is assigned to
     */
    protected LinkedList<Patient> patientList = new LinkedList<Patient>();

    /**
     * Initialize a Doctor object with given name
     * @param name String that is the Doctor's name
     */
    public Doctor(String name){
        super(name);
    }

    /**
     * Adds a patient to the doctors list of patients
     * @param p THe Patient to be added to the doctors list
     */
    public void addPatient(Patient p){
        patientList.add(p);
    }

    /**
     * Removes a patient with the given health card number
     * @param targetHealthCard integer that is the health card number of the targeted person
     */
    public void removePatient(int targetHealthCard){
        for(int i = 0; i < patientList.size(); i++){
            Patient p = patientList.get(i);
            if(p.getHealthNumber() == targetHealthCard){
                patientList.remove(i);
                return;
            }
        }
    }

    /**
     * Checks if the person specified is in the doctors assigned patients
     * @param targetHealthCard integer that is the health card number of the patient being looked for
     * @return Boolean that is true if the person is in the list, false otherwise
     */
    public boolean hasPatient(int targetHealthCard){
        for(int i = 0; i < patientList.size(); i++){
            Patient p = patientList.get(i);
            if(p.getHealthNumber() == targetHealthCard){
                return true;
            }
        }
        return false;
    }

    /**
     * Creates a printable string that contains the information for the Doctor
     * @return A formatted string with information of the Doctor
     */
    public String toString(){
        String d_string = "Doctor - Name: " + this.getName() + "  Patients: ";
        for(Patient p : patientList){
            d_string += p.getName() + " ";
        }
        return d_string;
    }

    /**
     * Testing for the Doctor class
     */
    public static void main(String[] args){
        Patient p1 = new Patient("Paul", 123);
        Patient p2 = new Patient("Greg", 404);
        Doctor d1 = new Doctor("Phil");
        Doctor d2 = new Doctor("Ames");

        //Testing addPatient()
        d1.addPatient(p1);
        d2.addPatient(p2);
        LinkedList<Patient> expectedPatients1 = new LinkedList<Patient>();
        expectedPatients1.add(p1);
        LinkedList<Patient> expectedPatients2 = new LinkedList<Patient>();
        expectedPatients2.add(p2);
        if(!d1.patientList.equals(expectedPatients1)){
            System.out.println("Error found in function addPatient(). Expected patient list to be " + expectedPatients1.toString() + " but returned " + d1.patientList.toString());
        }
        if(!d2.patientList.equals((expectedPatients2))){
            System.out.println("Error found in function addPatient(). Expected patient list to be " + expectedPatients2.toString() + " but returned " + d2.patientList.toString());
        }

        //Testing hasPatient()
        if(!d1.hasPatient(p1.getHealthNumber())){
            System.out.println("Error found in function hasPatient(). Patient is in doctors list, but returned false incorrectly");
        }
        if(d1.hasPatient(p2.getHealthNumber())){
            System.out.println("Error found in function hasPatient(). Patient is not in doctors list, but returned true incorrectly");
        }

        //Testing removePatient()
        d1.removePatient(p1.getHealthNumber());
        if(d1.hasPatient(p1.getHealthNumber())){
            System.out.println("Error found in function removePatient(). Patient is still in list after being called for removal");
        }

        //Testing toString()
        String expectedString1 = "Doctor - Name: Phil  Patients: ";
        String expectedString2 = "Doctor - Name: Ames  Patients: Greg ";
        String resultString1 = d1.toString();
        String resultString2 = d2.toString();
        if(!resultString1.equals(expectedString1)){
            System.out.println("Error found in function toString(). Expected and result did not match, printed on following lines.");
            System.out.println("Expected: " + expectedString1);
            System.out.println("Result:   " + resultString1);
        }
        if(!resultString2.equals(expectedString2)){
            System.out.println("Error found in function toString(). Expected and result did not match, printed on following lines.");
            System.out.println("Expected: " + expectedString2);
            System.out.println("Result: " + resultString2);
        }
    }
}
