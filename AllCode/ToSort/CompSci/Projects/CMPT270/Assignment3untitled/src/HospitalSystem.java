//Corbin Knipfel, 11232884, crk909

import java.util.TreeMap;
import java.util.Scanner;
import java.util.Arrays;

public class HospitalSystem {
    private TreeMap<Integer, Patient> patients = new TreeMap<>();
    private TreeMap<String, Doctor> doctors = new TreeMap<>();
    private Ward currentWard;
    private int firstBed, lastBed;
    private String wardName;
    private Scanner reader = new Scanner(System.in);

    public HospitalSystem() {
        System.out.println("Please enter the name of the ward:");
        this.wardName = reader.nextLine();
        System.out.println("Enter the integer value of the first bed label");
        while(true){
            if(this.reader.hasNextInt()){
                this.firstBed = reader.nextInt();
                break;
            }
            this.reader.next();
            System.out.println("This is not a valid input. Try again");
        }
        System.out.println("Enter the integer value of the last bed label. Must be larger than first label");
        while(true) {
            if(reader.hasNextInt()){
                lastBed = reader.nextInt();
                if(lastBed<firstBed){
                    System.out.println("This is not a valid input.");
                    continue;
                }
                else{
                    break;
                }
            }
            this.reader.nextLine();
            System.out.println("This is not a valid input. Try again");
        }
        currentWard = new Ward(wardName, firstBed, lastBed);
    }

    /**
     * Adds a Patient to the Hospital System
     */
    public void addPatient(){
        int healthCard;
        System.out.println("Enter the patients name:");
        String name = reader.next();
        System.out.println("Enter the patients Health Card Number");
        while(true){
            if(this.reader.hasNextInt()){
                healthCard = reader.nextInt();
                break;
            }
            this.reader.nextLine();
            System.out.println("This is not a valid input. Try again");
        }
        Patient p = new Patient(name, healthCard);
        patients.put(healthCard, p);
    }

    /**
     * Adds a Doctor to the Hospital System
     */
    public void addDoctor(){
        System.out.println("Enter the Doctors name");
        String name = reader.next();
        Doctor d = new Doctor(name);
        doctors.put(name, d);
    }

    /**
     * Adds a patient to the doctors list of patients, and the doctor to the patients list of doctors
     */
    public void assignDoctorToPatient(){
        int healthCard;
        System.out.println("Enter the name of the doctor");
        String name = reader.next();
        System.out.println("Enter the patients health card number");
        while(true){
            if(this.reader.hasNextInt()){
                healthCard = reader.nextInt();
                break;
            }
            System.out.println("This is not a valid input. Try again");
            this.reader.nextLine();
        }
        try{
            if (!doctors.keySet().contains(name)){
                throw new IllegalArgumentException("There is no doctor with this name");
            }
            if (!patients.keySet().contains(healthCard)){
                throw new IllegalArgumentException(("There is no patient with this health card number"));
            }
        }
        catch(IllegalArgumentException e){
            System.out.println(e);
            return;
        }
        Doctor d = doctors.get(name);
        Patient p = patients.get(healthCard);
        p.addDoctor(d);
        d.addPatient(p);


    }

    /**
     * Assigns a patient to a bed
     */
    public void assignBed(){
        int healthCard;
        int bedLabel;
        System.out.println("Enter the health card number of the patient being assigned a bed: ");
        while(true){
            if(this.reader.hasNextInt()){
                healthCard = reader.nextInt();
                break;
            }
            System.out.println("This is not a valid input. Please enter an integer");
            this.reader.nextLine();
        }
        System.out.println("Enter the bed label to assign the patient to");
        while(true){
            if(this.reader.hasNextInt()){
                bedLabel = reader.nextInt();
                break;
            }
            System.out.println("This is not a valid input. Please enter an integer");
            this.reader.nextLine();
        }
        try{
            if(!patients.keySet().contains(healthCard)){
                throw new IllegalArgumentException("There is no patient with this name");
            }
            if(!this.currentWard.isValidLabel(bedLabel)){
                throw new IllegalArgumentException("This bed does not exist in the ward");
            }
        }
        catch(IllegalArgumentException e){
            System.out.println(e);
            return;
        }
        Patient p = patients.get(healthCard);
        p.setBedLabel(bedLabel);
        currentWard.assignPatientToBed(p, bedLabel);
    }

    /**
     * Removes patient to doctor association in both directions
     */
    public void dropAssociation(){
        int healthCard;
        System.out.println("Enter the name of the doctor");
        String name = this.reader.next();
        System.out.println("Enter the patients health card number");
        while(true){
            if(this.reader.hasNextInt()){
                healthCard = reader.nextInt();
                break;
            }
            this.reader.nextLine();
            System.out.println("This is not a valid input. Please enter an integer");
        }
        try{
            if (!doctors.keySet().contains(name)){
                throw new IllegalArgumentException("There is not a doctor with this name");
            }
            if (!patients.keySet().contains(healthCard)){
                throw new IllegalArgumentException(("There is not a patient with this name"));
            }
        }
        catch(IllegalArgumentException e){
            System.out.println(e);
            return;
        }
        Patient p = patients.get(healthCard);
        Doctor d = doctors.get(name);
        d.removePatient(healthCard);
        p.removeDoctor(name);
    }

    /**
     * Creates a string that can be printed to
     * @return
     */
    public String toString(){
        String hospitalString = currentWard.toString();
        hospitalString += "\nThe following bed labels are available: " + Arrays.toString(this.currentWard.availableBeds());
        hospitalString += "\nList of Patients: \n";
        for (int key : patients.keySet()){
            hospitalString += patients.get(key).toString() + "\n";
        }
        hospitalString += "\nList of Doctors: \n";
        for (String name : doctors.keySet()){
            hospitalString += doctors.get(name).toString() + "\n";
        }
        return hospitalString;
    }

    /**
     * Displays the state of the system to the terminal
     */
    public void systemState(){
        System.out.println("The current state of the Hospital System is:\n");
        System.out.println(this.toString());
    }

    /**
     * Displays a list of empty beds in the selected ward
     * Not implemented in this version
     */
    public void displayEmptyBeds(){
        System.out.println(" Sorry! This functionality does not exist yet.");
        return;
    }

    /**
     * Removes a patient from the hospital system
     * Not implemented in this version
     */
    public void releasePatient(){
        System.out.println(" Sorry! This functionality does not exist yet.");
        return;
    }

    public static void main(String[] args){
        HospitalSystem hospital1 = new HospitalSystem();
        int userCommand = 10;
        while(userCommand != 1){
            System.out.println("Please enter the number of what command you want to do:\n\t1: quit\n\t2: add new patient to system\n\t3: add new doctor to system\n\t4: assign a doctor to a patient\n\t5: display empty beds of ward\n\t6: assign patient to bed\n\t7: release a patient\n\t8: drop doctor/patient association\n\t9: Display current state of system");
            userCommand = 0; //Resets command after each loop
            while(userCommand < 1 | userCommand > 9){
                if(hospital1.reader.hasNextInt()) {
                    userCommand = hospital1.reader.nextInt();
                }
                else{
                    hospital1.reader.nextLine();
                    System.out.println("This is not a valid input. Try again");
                }
            }
            switch(userCommand){
                case 1:
                    hospital1.systemState();
                    break;
                case 2:
                    hospital1.addPatient();
                    break;
                case 3:
                    hospital1.addDoctor();
                    break;
                case 4:
                    hospital1.assignDoctorToPatient();
                    break;
                case 5:
                    hospital1.displayEmptyBeds();
                    break;
                case 6:
                    hospital1.assignBed();
                    break;
                case 7:
                    hospital1.releasePatient();
                    break;
                case 8:
                    hospital1.dropAssociation();
                    break;
                case 9:
                    hospital1.systemState();
                    break;
            }
        }
    }
}
