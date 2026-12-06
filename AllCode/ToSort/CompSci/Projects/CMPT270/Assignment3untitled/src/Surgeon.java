//Corbin Knipfel, crk909, 11232884

/**
 * Extension of the Doctor class specifying that this doctor is a surgeon
 * Currently has no new functionality than Doctor
 */
public class Surgeon extends Doctor {
    /**
     * Initialize a Surgeon object with the given name
     * @param name String that will be the surgeons name
     */
    public Surgeon(String name){
        super(name);
    }

    /**
     * Creates a printable string that contains the information about the Surgeon
     * @return A formatted string that contains the Surgeons information
     */
    public String toString(){
        String s_string = "Surgeon - Name: " + this.getName() + "  Patients: ";
        for(Patient p : patientList){
            s_string += p.getName() + " ";
        }
        return s_string;
    }

    /**
     * Testing for Surgeon class
     */
    public static void main(String[] args){
        Surgeon s1 = new Surgeon("Chop");
        Patient p1 = new Patient("Paul", 123);

        //Testing toString()
        s1.addPatient(p1);
        String expectedString1 = "Surgeon - Name: Chop  Patients: Paul ";
        String resultString1 = s1.toString();
        if(!resultString1.equals(expectedString1)){
            System.out.println("Error found in function toString(). Expected and result did not match, and are printed on following lines");
            System.out.println("Expected: " + expectedString1);
            System.out.println("Result:   " + resultString1);
        }
    }

}
