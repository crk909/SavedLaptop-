//Corbin Knipfel, crk909, 11232884

/**
 * Models a person that is a patient in a hospital system.
 * Acts as a record saving their detials such as name, and health card number, and could be expanded to store other fields
 */
public class Person {
    /**
     * Stores the persons name as a string
     */
    private String name;
    /**
     * Stores the persons health card number as an integer
     */
    private int healthCard;

    /**
     * Creates an object of the person class, and sets instancing variables
     * @param name String of the persons name
     * @param healthCard integer representing the health card number of the person
     */
    public Person(String name, int healthCard){
        this.name = name;
        this.healthCard = healthCard;
    }

    /**
     * Gets the name of the person
     * @return String that is the persons name
     */
    public String getName(){
        return name;
    }

    /**
     * Changes the name of the person
     * @param newName String of the new name for the person
     */
    public void changeName(String newName){
        this.name = newName;
    }

    /**
     * Gets and returns the persons health card number
     * @return integer representing the patients health card number
     */
    public int getCard() {
        return healthCard;
    }

    /**
     * Creates a string to represent the information of the patient
     * @return String that can be printed to display the patients information
     */
    public String toString(){
        return "Name: " + name + " , Health Card Number: " + Integer.toString(healthCard);
    }


    public static void main(String[] args) {
        //Creating test Person objects
        Person p1 = new Person("Bob", 1312);
        Person p2 = new Person("Charles", 54231);

        // Testing methods that do not rely on any other methods

        //Testing for getName function
        String expected_getName_1 = "Bob";
        String result_getName_1 = p1.getName();
        if (!result_getName_1.equals(expected_getName_1)) {
            System.out.println("Error found in Person.getName() function (t1). Returned " + result_getName_1 + " when expecting " + expected_getName_1);
        }

        String expected_getName_2 = "Charles";
        String result_getName_2 = p2.getName();
        if (!result_getName_2.equals(expected_getName_2)) {
            System.out.println("Error found in Person.getName() function (t2). Returned " + result_getName_2 + " when expecting " + expected_getName_2);
        }

        //Testing for getCard function
        int expected_getCard_1 = 1312;
        int result_getCard_1 = p1.getCard();
        if (result_getCard_1 != expected_getCard_1) {
            System.out.println("Error found in Person.getCard() function (t1). Returned " + result_getCard_1 + " when expecting " + expected_getCard_1);
        }

        int expected_getCard_2 = 54231;
        int result_getCard_2 = p2.getCard();
        if (result_getCard_2 != expected_getCard_2) {
            System.out.println("Error found in Person.getCard() function (t2). Returned " + result_getCard_2 + " when expecting " + expected_getCard_2);
        }

        //Testing functions that rely on the now tested functions

        //Testing changeName function
        p1.changeName("Greg");
        if (!p1.getName().equals("Greg")) {
            System.out.println("Error found in Person.changeName() function (t1). Name was " + p1.getName() + " when expecting Greg");
        }

        p2.changeName("Frank");
        if (!p2.getName().equals("Frank")) {
            System.out.println("Error found in Person.changeName() function (t2). Name was " + p2.getName() + " when expecting Frank");
        }

        //Testing toString function
        String expected_string_1 = "Name: Greg , Health Card Number: 1312";
        if (!p1.toString().equals(expected_string_1)) {
            System.out.println("Error found in Person.toString() function (t1). Expected result followed by actual result printed below");
            System.out.println(expected_string_1);
            System.out.println(p1.toString());
        }

        String expected_string_2 = "Name: Frank , Health Card Number: 54231";
        if (!p1.toString().equals(expected_string_1)) {
            System.out.println("Error found in Person.toString() function (t2). Expected result followed by actual result printed below");
            System.out.println(expected_string_2);
            System.out.println(p2.toString());
        }
    }
}
