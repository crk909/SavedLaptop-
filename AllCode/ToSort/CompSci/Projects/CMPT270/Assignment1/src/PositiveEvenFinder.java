//Corbin Knipfel, crk909, 11232884, CMPT 270
import java.util.Arrays;

/**
 * After being given an integer array, makes a new array containing only the positive even integers from the first array
 */

public class PositiveEvenFinder {
    public static void main(String[] args) {
        int[] inputs = {1, 2, 3, 4, 5};
        int[] result = findPositiveEvens(inputs);
        int[] expected = {2, 4};
        if (! Arrays.equals(result, expected)) {
            System.out.println("Testing fault: findPositiveEvens returned " + Arrays.toString(result) + " on inputs" + Arrays.toString(inputs) +
                    ". Did not find correct even numbers" + Arrays.toString(expected));
        }
    }

    /**
     * Finds the even positive integers in a given int array
     * @param numbers: An int array containing any number of integers
     * @return Creates and returns a new int array containing only the even positive integers from the input array
     */
    private static int[] findPositiveEvens(int[] numbers) {
        int evenCount = 0;
        for (int num : numbers){
            if (num % 2 == 0 && num > 0){
                evenCount++;
            }
        }
        int[] evens = new int[evenCount];
        evenCount = 0;
        for (int num : numbers){
            if (num % 2 == 0 && num > 0){
                evens[evenCount] = num;
                evenCount++;
            }
        }
        return evens;
    }
}
