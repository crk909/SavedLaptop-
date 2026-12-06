//Corbin Knipfel, 11232884, crk909

import java.util.*;

/**
 * The model of a Patient to be a part of a Hospital System
 * The Patient has a name and health card number that cannot be changed
 * They also have a bed label which can change, and a list of
 */
public class Patient extends Person
{
    /**
     * The label of the bed the person is in. -1 if not assigned to a bed
     */
    int bedLabel;

    /**
     * List containing the doctor objects that are assigned to the patient
     */
    LinkedList<Doctor> doctorList = new LinkedList<Doctor>();

    /**
     * Initialize a Patient object with given name and number
     * @param name String of the patient's name
     * @param cardNumber int of the patient's health card number
     */
    public Patient(String name, int cardNumber){
        super(name, cardNumber);
        this.bedLabel = -1;
    }

    /**
     * Gets the bed label of the person
     * @return integer of the label of the bed the person is in
     */
    public int getBedLabel(){
        return this.bedLabel;
    }

    /**
     * Changes the bed label to be the integer given as input
     * @param newLabel Integer this is the new value for the bedLabel
     */
    public void setBedLabel(int newLabel){
        this.bedLabel = newLabel;
    }

    /**
     * Adds a doctor object to the list of the patients doctors
     * @param d The doctor to be added
     */
    public void addDoctor(Doctor d){
        doctorList.add(d);
    }

    /**
     * Removes a doctor with the given name from the patients list of doctors
     * @param targetName String of the name of the doctor to be removed
     */
    public void removeDoctor(String targetName){
        for(int i = 0; i < doctorList.size(); i++){
            Doctor d = doctorList.get(i);
            if (d.getName().equals(targetName)){
                doctorList.remove(i);
                return;
            }
        }
    }

    /**
     * Checks whether a doctor is currently assigned to the patient
     * @param targetName String of the name of the doctor being checked for
     * @return Boolean that is true if the doctor is assigned to the patient, false otherwise
     */
    public boolean hasDoctor(String targetName){
        for(int i = 0; i < doctorList.size(); i++){
            Doctor d = doctorList.get(i);
            if(d.getName().equals(targetName)){
                return true;
            }
        }
        return false;
    }

    /**
     * Creates a printable string that contains all the information of the toString
     * @return Formatted string containing overview of the patient's information
     */
    public String toString(){
        String p_string = "Name: " + this.getName() +"  Health Card Number: " + this.getHealthNumber() + "  Bed Label: " + this.getBedLabel() + "  Doctors: ";
        for(Doctor d: doctorList){
            p_string += d.getName() + " ";
        }
        return p_string;
    }

    /**
     * Main method for testing the Patients class
     */
    public static void main(String[] args){
        Patient p1 = new Patient("Paul", 123);
        Patient p2 = new Patient("Greg", 404);
        Doctor d1 = new Doctor("Phil");

        //Testing getBedLabel()
        if(p1.getBedLabel()!=-1){
            System.out.println("Error found in getBedLabel() function. Returned " + p1.getBedLabel() + " but expected -1");
        }

        //Testing getName()
        if(!p1.getName().equals("Paul")){
            System.out.println("Error found in getName() function. Returned " + p1.getName() + " but expected Paul");
        }
        if(!p2.getName().equals("Greg")) {
            System.out.println("Error found in getName() function. Returned " + p2.getName() + " but expected Greg");
        }

        //Testing setLabel()
        p1.setBedLabel(10);
        p2.setBedLabel(11);
        if(p1.getBedLabel()!=10){
            System.out.println("Error found in setLabel function. bedLabel should be 10, but instead was " + p1.getBedLabel());
        }
        if(p2.getBedLabel()!=11){
            System.out.println("Error found in setLabel function. bedLabel should be 11, but instead was " + p2.getBedLabel());
        }

        //Testing addDoctor()
        p1.addDoctor(d1);
        LinkedList<Doctor> expectedDoctors = new LinkedList<Doctor>();
        expectedDoctors.add(d1);
        if(!expectedDoctors.equals(p1.doctorList)){
            System.out.println("Error found in addDoctor() function. doctorList should contain the doctor d1, but does not");
        }

        //Testing hasDoctor()
        if(!p1.hasDoctor(d1.getName())){
            System.out.println("Error found in hasDoctor() function. p1 does have doctor d1, but returned false");
        }

        //Testing removeDoctor
        p1.removeDoctor(d1.getName());
        if(p1.hasDoctor(d1.getName())){
            System.out.println("Error in hasDoctor() function. p1 should not have d1 as a doctor");
        }

        //Testing toString
        p2.addDoctor(d1);
        String expectedString1 = "Name: Paul  Health Card Number: 123  Bed Label: 10  Doctors: ";
        String expectedString2 = "Name: Greg  Health Card Number: 404  Bed Label: 11  Doctors: Phil ";
        String resultString1 = p1.toString();
        String resultString2 = p2.toString();
        if(!resultString1.equals(expectedString1)){
            System.out.println("Error found in toString function. Expected String and Resultant String will be printed on following lines.");
            System.out.println(expectedString1);
            System.out.println(resultString1);
        }
        if(!resultString2.equals(expectedString2)){
            System.out.println("Error found in toString function. Expected String and Resultant String will be printed on following lines.");
            System.out.println(expectedString2);
            System.out.println(resultString2);
        }

    }
}
