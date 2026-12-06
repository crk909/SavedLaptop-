//Corbin Knipfel, crk909, 11232884, CMPT 270 Assignment 1 Q1

/**
 * Averages a given array and prints the result
 */

public class ArrayAverager {
    public static void main(String[] args) {
        double numberArray[] = {1, 3, 4, 5};
        double avgValue = average(numberArray);
        System.out.println("average = " + avgValue);
    }

    /**
     * Finds the average of the numbers given as input
     * @param numbers: Array of Doubles containing any numbers to be calculated for the average
     * @return A double that represents the average value of the doubles in the array
     */
    private static double average(double[] numbers){
        int size = numbers.length;
        double sum = 0;
        for(int i = 0; i < size; i++){ //Loops through each number in a given array to sum them
            sum += numbers[i];
        }
        return sum/size;
    }
}
