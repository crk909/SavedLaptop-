//Corbin Knipfel, crk909, 11232884

package startup;
import commands.*;
import containers.*;
import entities.Ward;
import entities.Doctor;
import entities.Patient;
import userInterfaces.ConsoleIO;
import userInterfaces.DialogIO;
import userInterfaces.InputOutputInterface;

import javax.swing.*;
import java.util.TreeMap;
import java.util.Collection;

/**
 * A simple hospital system with only one ward.  Patients and doctors can be created,
 * and patients assigned to a doctor and/or placed in a bed of the ward.
 */
public class HospitalSystem{
    /**
     * The keyed dictionary of all patients.
     */
    private TreeMap<Integer, Patient> patients;

    /**
     * The keyed dictionary of all doctors.
     */
    private TreeMap<String, Doctor> doctors;

    /**
     * The ward to be handled.
     */
    private Ward ward;

    /**
     * An interface to control the system
     */
    public InputOutputInterface ioInterface;

    /**
     * Initialize an instance of the hospital ward
     * relies on user-input to get the relavent information
     */
    public HospitalSystem(int choice) {

        if(choice == 0){
            ioInterface = new DialogIO();
        }
        else{ //If user closes without picking, this will be default option
            ioInterface = new ConsoleIO();
        }
        patients = PatientMapAccess.dictionary();
        doctors = DoctorMapAccess.dictionary();

        // get the ward information
        ioInterface.outputString("Initializing the system...");
        ioInterface.outputString("Getting Ward information...");
        String name = ioInterface.readString("Enter the name of the Ward: ");

        int firstBedNum = ioInterface.readInt("Enter the integer label of the first bed: ");

        int lastBedNum = ioInterface.readInt("Enter the integer label of the last bed: ");
        WardAccess.initialize(name, firstBedNum, lastBedNum);
        ward = WardAccess.ward();
    }

    /**
     * Read the information for a new patient and then add the patient
     * to the dictionary of all patients.
     */
    public void addPatient()
    {
        //Reading input
        ioInterface.outputString("Getting Patient information...");
        String name = ioInterface.readString("Enter the name of the patient: ");
        int healthNum  = ioInterface.readInt("Enter the health number of the patient: ");

        //Checking validity and retrieving patient and doctor
        if (patients.containsKey(healthNum))
        {
            throw new RuntimeException("Patient with the health number " + healthNum + " already exists");
        }
        else
        {
            Patient p = new Patient(name, healthNum);
            Patient result = patients.put(healthNum, p);

            // checking to make sure the the key was unique
            if (result != null)
            {
                patients.put(healthNum, result);  // put the original patient back
                throw new RuntimeException("Health number in the patient dictionary even "
                        + "though containsKey failed.  Number " + healthNum + " not entered.");
            }
        }
    }

    /**
     * Read the information for a new doctor and then add the doctor
     * to the dictionary of all doctors.
     */
    public void addDoctor()
    {
        //Get Doctor information
        ioInterface.outputString("Getting Doctor information...");
        String name = ioInterface.readString("Enter the name of the doctor: ");
        String response = ioInterface.readString("Is the doctor a surgeon? (yes or no)");

        //Calls the Command class to perform the functionality
        NewDoctor curCommand = new NewDoctor();
        curCommand.addDoctor(name, response);
    }

    /**
     * Assign a doctor to take care of a patient.
     */
    public void assignDoctorToPatient()
    {
        //Gets the Patient information
        ioInterface.outputString("Assigning a new Doctor-Patient Association...");
        ioInterface.outputString("Getting Patient information...");
        int healthNumber = ioInterface.readInt("Enter the health number of the patient: ");

        //Gets Doctor information
        ioInterface.outputString("Getting Doctor information...");
        String name = ioInterface.readString("Enter the name of the doctor: ");

        //Calls the Command class to perform the functionality
        AssignDoctor curCommand = new AssignDoctor();
        curCommand.doctorPatientRelationship(healthNumber, name);
    }

    /**
     * Assign a patient to a specific bed.
     */
    public void assignBed()
    {
        //Getting Patient information
        ioInterface.outputString("Assigning a Patient to a Bed...");
        ioInterface.outputString("Getting Patient information...");
        int healthNumber = ioInterface.readInt("Enter the health number of the patient: ");

        //Getting patient and checking validity
        Patient p = patients.get(healthNumber);
        if (p == null)
            throw new RuntimeException("There is no patient with health number "
                    + healthNumber);

        if (p.getBedLabel() != -1)
            throw new RuntimeException("Patient " + p
                    + " is already in a bed so cannot be assigned a new bed");

        //Getting bed Number and checking validity
        int bedNum = ioInterface.readInt("Enter the bed number for the patient: ");
        if (bedNum < ward.getMinBedLabel() || bedNum > ward.getMaxBedLabel())
            throw new RuntimeException("Bed label " + bedNum + " is not valid, as "
                    + "the value must be between " + ward.getMinBedLabel()
                    + " and " + ward.getMaxBedLabel());

        p.setBedLabel(bedNum);
        ward.assignPatientToBed(p, bedNum);
    }

    /**
     * Drop the association between a doctor and a patient.
     */
    public void dropAssociation()
    {
        //Gets Patient information
        ioInterface.outputString("Dropping a new Doctor-Patient Association...");
        ioInterface.outputString("Getting Patient information...");
        int healthNumber = ioInterface.readInt("Enter the health number of the patient: ");

        //Gets Doctor information
        ioInterface.outputString("Getting Doctor information...");
        String name = ioInterface.readString("Enter the name of the doctor: ");

        //Calls the Command class to perform the functionality
        DropDoctor curCommand = new DropDoctor();
        curCommand.dropAssociation(name, healthNumber);
    }

    /**
     * Displays the system state
     */
    public void systemState()
    {
        ioInterface.outputString(this.toString());
    }

    /**
     * Return a string representation of the HospitalSystem
     * @return a string representation of the HospitalSystem
     */
    public String toString() {
        String result = "\nThe patients in the system are \n";
        Collection<Patient> patientsColl = patients.values();
        for (Patient p: patientsColl)
            result = result + p;
        result = result + "\nThe doctors in the system are \n";
        Collection<Doctor> doctorsColl = doctors.values();
        for (Doctor d: doctorsColl)
            result = result + d;
        result = result + "\nThe ward is " + ward;
        return result;
    }

    /**
     * Display the empty beds for the ward.
     */
    public void displayEmptyBeds()
    {
        //Calls the Command class to perform the functionality
        EmptyBeds curCommand = new EmptyBeds(ioInterface);
        curCommand.displayEmptyBeds();
    }


    /**
     * Release a patient from the ward.
     */
    public void releasePatient()
    {
        //Getting patient information
        ioInterface.outputString("Releasing a Patient from the Ward...");
        ioInterface.outputString("Getting Patient's information...");
        int healthNumber = ioInterface.readInt("Enter the health card number of the patient: ");

        //Getting Patient and checking validity
        Patient p = patients.get(healthNumber);
        if (p == null) {
            throw new RuntimeException("There is no patient with health card number " + healthNumber);
        }

        //Remove from Doctors
        for(String key: doctors.keySet()) {
            Doctor d = doctors.get(key);
            if(d.hasPatient(p.getHealthNumber())){
                d.removePatient(healthNumber);
            }
        }
        //Remove from Ward
        int bedLabel =  p.getBedLabel();
        ward.freeBed(bedLabel);

        //Remove from Patients
        patients.remove(healthNumber);



    }

    /**
     * Run the hospital system.
     * @param args not used
     */
    public static void main(String[] args)
    {
        JFrame frame = new JFrame();
        frame.setSize(300,400);
        frame.pack();
        frame.setTitle("Dialog IO");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Object[] options = {"Dialog IO", "Console IO"};
        int choice = JOptionPane.showOptionDialog(frame,
                "Which IO method would you like to use?",
                "Method choice",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[1]);

        HospitalSystem sys = new HospitalSystem(choice);

        int task = -1;

        String[] taskOptions = {"quit", "add a new patient", "add a new doctor", "assign a doctor to a patient", "display the empty beds of the ward", "assign a patient a bed", "release a patient", "drop doctor-patient association", "display current system state"};

        try{
            while(task != 1) {
                task = sys.ioInterface.readChoice(taskOptions);

                if (task == 1)
                    sys.systemState();
                else if (task == 2)
                    sys.addPatient();
                else if (task == 3)
                    sys.addDoctor();
                else if (task == 4)
                    sys.assignDoctorToPatient();
                else if (task == 5)
                    sys.displayEmptyBeds();
                else if (task == 6)
                    sys.assignBed();
                else if (task == 7)
                    sys.releasePatient();
                else if (task == 8)
                    sys.dropAssociation();
                else if (task == 9)
                    sys.systemState();
                else
                    sys.ioInterface.outputString("Invalid option, try again.");
            }
        } catch (RuntimeException e) {
            sys.ioInterface.outputString(e.getMessage());
        } finally{
            sys.ioInterface.outputString("HospitalSystem closed");
        }
    }
}