//Corbin Knipfel, crk909, 11232884
import java.util.Arrays;

/**
 * Represents a ward of a hospital system. Stores an array of beds corresponding to patients in the ward
 * Also keeps track of bed numbers and the name of the ward
 */
public class Ward {
    /**
     * String representing the name of the ward
     */
    private String wardName;
    /**
     * Integer storing the bed number of the first bed in the ward
     */
    private int firstBed;
    /**
     * Integer storing the bed number of the final bed in the ward
     */
    private int lastBed;
    /**
     * Array containing people mapped to an index representing a bed
     * Index is the number of their bed minus the number of the first bed in the ward
     */
    private Person[] beds;

    /**
     * Sets up a ward object and initializes variables
     * @param wardName String representing the name of the ward
     * @param firstBed Integer representing the number of the first bed in the array
     * @param lastBed Integer representing the number of the last bed in the array
     */
    public Ward(String wardName, int firstBed, int lastBed){
        this.wardName = wardName;
        this.firstBed = firstBed;
        this.lastBed = lastBed;
        beds = new Person[lastBed-firstBed+1];
        Arrays.fill(beds, null);
    }

    /**
     * Gets the name of the ward
     * @return String that is the name given to the ward
     */
    public String getName(){
        return this.wardName;
    }

    /**
     * Gets the number of the first bed in the ward
     * @return integer representing the first bed, which has the smallest number
     */
    public int getFirst(){
        return this.firstBed;
    }

    /**
     * Gets the number of the last bed in the ward
     * @return integer representing the last bed in the ward
     */
    public int getLast(){
        return this.lastBed;
    }

    /**
     * Converts the number of a bed to the index of it in the array
     * @param bedNumber integer that is the number of the bed
     * @return integer that is the index of the bed
     */
    public int toIndex(int bedNumber){
        return bedNumber - firstBed;
    }

    /**
     * Converts an index of a bed to the number of the bed in the ward
     * @param bedIndex integer index of the bed in the beds array
     * @return integer that is the number that corresponds to the bed in the ward
     */
    public int fromIndex(int bedIndex){
        return bedIndex + firstBed;
    }

    /**
     * Checks whether the bed is empty or not
     * @param bedNumber integer that is the number of the bed to be checked
     * @return boolean that represents if the bed is empty
     */
    public boolean isEmpty(int bedNumber){
        int bedIndex = toIndex(bedNumber);
        if (beds[bedIndex] == null){
            return true;
        }
        else{
            return false;
        }
    }

    /**
     * Returns the person object located in the given bed number
     * @param bedNumber integer that is the bed number to be looked in
     * @return Person object that is occupying the bed
     */
    public Person getPatient(int bedNumber){
        if (bedNumber < firstBed || bedNumber > lastBed){
            throw new IllegalArgumentException("No bed exists with this number");
        }
        if (isEmpty(bedNumber)){
            throw new IllegalStateException("Bed is empty");
        }
        else{
            return beds[toIndex(bedNumber)];
        }
    }

    /**
     * Sets a patient to occupy a bed
     * @param newPatient The Person object to be assigned to a bed
     * @param bedNumber The integer that is the ben number to assign the patient to
     */
    public void fillBed(Person newPatient, int bedNumber){
        if (bedNumber < firstBed || bedNumber > lastBed){
            throw new IllegalArgumentException("No bed exists with this number");
        }
        if (isEmpty(bedNumber)){
            beds[toIndex(bedNumber)] = newPatient;
        }
        else{
            throw new IllegalStateException("Bed is already occupied");
        }
    }

    /**
     * Converts the information of the ward to a string that can be printed to display its information
     * @return String containing information about the properties of the ward
     */
    public String toString(){
        String wardInfo = "Ward Name: " + wardName;
        for(int i = 0; i < beds.length; i++){
            wardInfo += "\n" + "Bed Number: " + (fromIndex(i));
            if(!isEmpty(fromIndex(i))){
                Person occupant = getPatient(fromIndex(i));
                wardInfo += " , Occupant: " + occupant.getName();
            }

        }
        return wardInfo;
    }

    public static void main(String[] args) {

        //Testing constructor class
        Ward w1 = new Ward("Ward 1", 430, 437);
        Ward w2 = new Ward("Ward 2", 435, 440);
        Person p1 = new Person("paul", 701);
        Person p2 = new Person("paul2", 702);
        Person p3 = new Person("paul", 703);
        Person p4 = new Person("paul", 704);
        Person p5 = new Person("paul", 705);
        Person p6 = new Person("paul", 706);

        if (!w1.wardName.equals("Ward 1")) {
            System.out.println("Error in construction of Ward 1. wardName is not set correctly");
        }
        if (!w2.wardName.equals("Ward 2")) {
            System.out.println("Error in construction of Ward 2. wardName is not set correctly");
        }

        if (w1.firstBed != 430) {
            System.out.println("Error in construction of Ward 1. firstBed is not set correctly");
        }
        if (w2.firstBed != 435) {
            System.out.println("Error in construction of Ward 2. firstBed is not set correctly");
        }

        if (w1.lastBed != 437) {
            System.out.println("Error in construction of Ward 1. lastBed is not set correctly");
        }
        if (w2.lastBed != 440) {
            System.out.println("Error in construction of Ward 2. lastBed is not set correctly");
        }

        if (w1.beds.length != 8) {
            System.out.println("Error in construction of Ward 1. Length of beds is wrong");
        }
        if (w2.beds.length != 6) {
            System.out.println("Error in construction of Ward 1. Length of beds is wrong");
        }

        //Testing for getName
        String expected_getName_1 = "Ward 1";
        String result_getName_1 = w1.getName();
        if (!result_getName_1.equals(expected_getName_1)) {
            System.out.println("Error in getName() function (t1). Returned " + result_getName_1 + " but expected " + expected_getName_1);
        }
        String expected_getName_2 = "Ward 2";
        String result_getName_2 = w2.getName();
        if (!result_getName_2.equals(expected_getName_2)) {
            System.out.println("Error in getName() function (t2). Returned " + result_getName_2 + " but expected " + expected_getName_2);
        }

        //Testing for getFirst
        int expected_getFirst_1 = 430;
        int result_getFirst_1 = w1.getFirst();
        if (result_getFirst_1 != expected_getFirst_1) {
            System.out.println("Error in getFirst() function (t1). Returned " + result_getFirst_1 + " but expected " + expected_getFirst_1);
        }
        int expected_getFirst_2 = 435;
        int result_getFirst_2 = w2.getFirst();
        if (result_getFirst_2 != expected_getFirst_2) {
            System.out.println("Error in getFirst() function (t2). Returned " + result_getFirst_2 + " but expected " + expected_getFirst_2);
        }

        //Testing for getLast
        int expected_getLast_1 = 437;
        int result_getLast_1 = w1.getLast();
        if (expected_getLast_1 != result_getLast_1) {
            System.out.println("Error in getLast() function (t1). Returned " + result_getLast_1 + " but expected " + expected_getLast_1);
        }
        int expected_getLast_2 = 440;
        int result_getLast_2 = w2.getLast();
        if (expected_getLast_2 != result_getLast_2) {
            System.out.println("Error in getLast() function (t2). Returned " + result_getLast_2 + " but expected " + expected_getLast_2);
        }

        //Testing toIndex
        int to_index_1 = w1.toIndex(431);
        if (to_index_1 != 1) {
            System.out.println("Error in toIndex() (t1). Returned " + to_index_1 + " but expected " + 1);
        }
        int to_index_2 = w2.toIndex(435);
        if (to_index_2 != 0) {
            System.out.println("Error in toIndex() (t2). Returned " + to_index_2 + " but expected " + 0);
        }
        int to_index_3 = w2.toIndex(440);
        if (to_index_3 != 5) {
            System.out.println("Error in toIndex() (t3). Returned " + to_index_3 + " but expected " + 5);
        }

        //Testing fromIndex
        int from_index_1 = w1.fromIndex(1);
        if (from_index_1 != 431) {
            System.out.println("Error in fromIndex() (t1). Returned " + from_index_1 + " but expected " + 431);
        }
        int from_index_2 = w2.fromIndex(0);
        if (from_index_2 != 435) {
            System.out.println("Error in fromIndex() (t2). Returned " + from_index_2 + " but expected " + 435);
        }
        int from_index_3 = w2.fromIndex(5);
        if (from_index_3 != 440) {
            System.out.println("Error in fromIndex() (t3). Returned " + from_index_3 + " but expected " + 440);
        }

        //Testing isEmpty
        if (!w1.isEmpty(436)) {
            System.out.println("Error in isEmpty() (t1). Should return true since bed is empty, but returned false");
        }
        w1.fillBed(p1, 436); //Additionally, this shows that fillBed at least puts something there
        if (w1.isEmpty(436)) {
            System.out.println("Error in isEmpty() (t2). Should return false since bed is filled, but returned true");
        }

        //Testing fillBed
        w2.fillBed(p2, 435);
        w2.fillBed(p3, 436);
        boolean fillBed_occupiedException = false;
        try {  //Testing giving input of already occupied bed
            w2.fillBed(p4, 435);
        } catch (IllegalStateException e1) {
            fillBed_occupiedException = true;
        }
        if (!fillBed_occupiedException) {
            System.out.println("Error in fillBed() t(1), should have triggered IllegalStateException but did not");
        }

        boolean fillBed_OutOfBoundsException = false;
        try { //Testing giving index out of bounds
            w1.fillBed(p3, 429);
        } catch (IllegalArgumentException e2) {
            fillBed_OutOfBoundsException = true;
        }
        if (!fillBed_OutOfBoundsException) {
            System.out.println("Error found in fillBed() (t2), should have triggered IllegalArgumentException but did not");
        }

        //Testing getPatient
        boolean getPatient_EmptyBed = false;
        try { //Testing for asking for non-existent patient
            w1.getPatient(437);
        } catch (IllegalStateException e3) {
            getPatient_EmptyBed = true;
        }
        if (!getPatient_EmptyBed) {
            System.out.println("Error found in getPatient() (t1). Should have triggered IllegalStateException but did not");
        }
        boolean getPatient_OutOfBounds = false;
        try { //Testing for giving for non-existent bed
            w1.getPatient(456);
        } catch (IllegalArgumentException e4) {
            getPatient_OutOfBounds = true;
        }
        if (!getPatient_OutOfBounds) {
            System.out.println("Error found in getPatient() (t2). Should have triggered IllegalArgumentException but did not");
        }
        Person gotten_1 = w1.getPatient(436);
        Person gotten_2 = w2.getPatient(435);
        if (gotten_1 != p1) {
            System.out.println("Error in getPatient() (t1). Expected Person object (" + p1 + ") but got (" + gotten_1 + ") instead.");
        }
        if (gotten_2 != p2) {
            System.out.println("Error in getPatient() (t2). Expected Person object (" + p2 + ") but got (" + gotten_2 + ") instead.");
        }

        //Testing toString
        String expected_string_1 = "Ward Name: Ward 1\nBed Number: 430\nBed Number: 431\nBed Number: 432\nBed Number: 433\nBed Number: 434\nBed Number: 435\nBed Number: 436 , Occupant: paul\nBed Number: 437";
        String result_string_1 = w1.toString();
        if (!expected_string_1.equals(result_string_1)) {
            System.out.println("Error found in toString() (t1). Expected return and actual return printed below");
            System.out.println(expected_string_1);
            System.out.println(result_string_1);
        }
        w2.fillBed(p5, 440);
        w2.fillBed(p6, 438);

        String expected_string_2 = "Ward Name: Ward 2\nBed Number: 435 , Occupant: paul2\nBed Number: 436 , Occupant: paul\nBed Number: 437\nBed Number: 438 , Occupant: paul\nBed Number: 439\nBed Number: 440 , Occupant: paul";
        String result_string_2 = w2.toString();
        if (!expected_string_2.equals(result_string_2)) {
            System.out.println("Error found in toString() (t2). Expected return and actual return printed below");
            System.out.println(expected_string_2);
            System.out.println(result_string_2);
        }
    }
}
