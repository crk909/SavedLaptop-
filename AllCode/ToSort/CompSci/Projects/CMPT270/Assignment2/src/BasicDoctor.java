//Corbin Knipfel, crk909, 11232884

/**
 * Represents a doctor in a hospital system
 * Has very little functionality as of now, just stores and allows access to a name for the doctor
 */
public class BasicDoctor {
    /**
     * String representing the doctor's name
     */
    private String name;

    /**
     * Creates an object of the Doctor class
     * @param name String of the name of the doctor
     */
    public BasicDoctor(String name){
        this.name = name;
    }

    /**
     * Gets the name of the doctor
     * @return String that is the doctors name
     */
    public String getName(){
        return name;
    }

    /**
     * Changes the doctors name to a new string
     * @param newName String to become the new name for the doctor
     */
    public void changeName(String newName){
        this.name = newName;
    }

    /**
     * Creates a string that can be printed to show the doctor's information
     * @return String containing information about the doctor
     */
    public String toString(){
        return "Name: " + name;
    }


    public static void main(String[] args){
        BasicDoctor d1 = new BasicDoctor("Mercy");

        //Testing getName
        String expected_getName = "Mercy";
        String result_getName = d1.getName();
        if (!result_getName.equals(expected_getName)){
            System.out.println("Error found in BasicDoctor.getName() function. Returned " + result_getName + " but expected " + expected_getName);
        }

        //Testing changeName
        d1.changeName("Medic");
        if (!d1.getName().equals("Medic")){
            System.out.println("Error found in BasicDoctor.changeName() function. Returned "+ d1.getName() + " but expected Medic");
        }

        //Testing toString
        String expected_string = "Name: Medic";
        String result_string = d1.toString();
        if (!result_string.equals(expected_string)){
            System.out.println("Error found in BasicDoctor.toString() function. Expected and result printed on the following lines");
            System.out.println(expected_string + "\n" + result_string);
        }
    }
}
