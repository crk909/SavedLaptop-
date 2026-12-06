//Corbin Knipfel, 11232884, crk909

import lib280.exception.InvalidArgument280Exception;
import lib280.list.ArrayedList280;
import lib280.list.BilinkedList280;
import lib280.list.LinkedList280;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class RadixSortMSD {

	/** Variable for holding the  */
	int radix;

	/**
	 * Call to perform a radix sort of the given radix on the specified array of Strings
	 *
	 * @param keys Array of Strings to be sorted
	 * @param radix The radix to use for this sort
	 */
	public RadixSortMSD(String[] keys, int radix){
		this.radix = radix;

		BilinkedList280<String> listInput = new BilinkedList280<>();
		for(int i = 0; i < keys.length; i++){
			listInput.insertLast(keys[i]);
		}
		BilinkedList280<String> sorted = sortByDigit(listInput, 0);

		//Overwrite old keys array.
		sorted.goFirst();
		int overwrite = 0; //Index being overwritten
		while(overwrite < keys.length){
			keys[overwrite] = sorted.item();
			sorted.goForth();
			overwrite++;
		}
	}

	/**
	 * Recursively preform a RadixSort on the given List of Strings
	 * @precond All strings should be uppercase without spaces for this to function
	 *
	 * @param keys BilinkedList280 of strings to be sorted
	 * @param position Character to sort by. 0 is first character, 1 is next, etc.
	 * @return BilinkedLists280 containing Strings, which should be fully sorted
	 */
	public BilinkedList280<String> sortByDigit(BilinkedList280<String> keys, int position) throws InvalidArgument280Exception {

		//Initialize Array to use for sorting, as well as each BilinkedList in the indices
		BilinkedList280<String>[] resultArray = new BilinkedList280[radix];
		for(int r = 0; r < radix; r++){
			resultArray[r] = new BilinkedList280<String>();
		}

		//Sort each String into the array
		char temp;
		keys.goFirst();
		while(keys.itemExists()){
			try{
				//Get character to sort by, then convert the ascii value to index
				temp = keys.item().charAt(position);
				int index = (int)temp - 64;
				resultArray[index].insertLast(keys.item());
			}

			//If error in accessing index, then it had no next character, so it goes before any of the others
			catch(Exception e){
				resultArray[0].insertLast(keys.item());
			}
			keys.goForth();
		}

		//Recursively call on any sublist with multiple elements (Skip 0, since these strings are past the end of index
		for(int i = 1; i < radix; i++){
			if(!resultArray[i].isEmpty())
				//If the list has at least two distinct elements, then call recursively on next digit to sort them
				//They will be recursively binned, then added back together in order by recombine
				if(!resultArray[i].firstItem().equals(resultArray[i].lastItem())) resultArray[i] = sortByDigit(resultArray[i], position+1);
		}

		//Recombine results into a bilinked list then return
		return recombine(resultArray);
	}

	/**
	 * Method for recombining an array of lists back into a single list
	 *
	 * @param arrayOfLists array of BilinkedList280 containing strings to combine
	 * @return BilinkedList280 containing strings that is composite of all in array
	 */
	private BilinkedList280<String> recombine(BilinkedList280<String>[] arrayOfLists) {
		//Start with getting first linked list
		BilinkedList280<String> combined = new BilinkedList280<String>();
		BilinkedList280<String> temp;

		//Loops through each list in array, adding to each element to end of the combined list
		for(int i = 0; i < arrayOfLists.length; i++){
			temp = arrayOfLists[i];
			if(!temp.isEmpty()){
				temp.goFirst();
				while(temp.itemExists()) {
					combined.insertLast(temp.item());
					temp.goForth();
				}
			}
		}

		return combined;
	}
	
	public static void main(String[] args) {
		
		// *************************************************************
		// Change the input file by changing the line below.
		// *************************************************************
		String inputFile = "words-basictest.txt";
		
		// Initialize a scanner to read the input file.
		Scanner S = null;
		try {
			S = new Scanner(new File(inputFile));  
		} catch (FileNotFoundException e) {
			System.out.println("Error: " + inputFile + "was not found.");
			return;
		}
		
		// Read the first line of the file and convert it to an integer to see how many
		// words are in the file.
		int numWords = Integer.valueOf(S.nextLine());
		
		// Initialize an array large enough to store numWords words.
		String items[] = new String[numWords];
		
		// Read each word from the input file and store it in the next free element of 
		// the items array.
		int j=0;
		while(S.hasNextLine()) {
			items[j++] = S.nextLine().toUpperCase();
		}
		S.close();
		System.out.println("Done reading " + numWords + " words.");
		

		// Test and time your radix sort.
		long startTime = System.nanoTime();

		new RadixSortMSD(items, 27);

		long stopTime = System.nanoTime();
		
		// Uncomment this section if you want the sorted list to be printed to the console.
		// (Good idea for testing with words-basictest.txt; leave it commented out though
		// for testing files with more than 50 words).
		/*
		for(int i=0; i < items.length; i++) {
			System.out.println(items[i]);
		}
		*/
		
		// Print out how long the sort took in milliseconds.
		System.out.println("Sorted " + items.length + " strings in " + (stopTime-startTime)/1000000.0 + "ms");
	
	}
	
}
