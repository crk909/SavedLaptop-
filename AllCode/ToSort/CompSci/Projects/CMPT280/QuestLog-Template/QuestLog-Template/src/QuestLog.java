//Corbin Knipfel, 11232884, crk909

import com.opencsv.CSVReader;
import lib280.base.Pair280;
import lib280.hashtable.KeyedChainedHashTable280;
import lib280.list.LinkedList280;
import lib280.tree.OrderedSimpleTree280;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;

// This project uses a JAR called opencsv which is a library for reading and
// writing CSV (comma-separated value) files.
// 
// You don't need to do this for this project, because it's already done, but
// if you want to use opencsv in other projects on your own, here's the process:
//
// 1. Download opencsv-3.1.jar from http://sourceforge.net/projects/opencsv/
// 2. Drag opencsv-3.1.jar into your project.
// 3. Right-click on the project in the package explorer, select "Properties" (at bottom of popup menu)
// 4. Choose the "Libraries" tab
// 5. Click "Add JARs"
// 6. Select the opencsv-3.1.jar from within your project from the list.
// 7. At the top of your .java file add the following imports:
//        import java.io.FileReader;
//        import com.opencsv.CSVReader;
//
// Reference documentation for opencsv is here:  
// http://opencsv.sourceforge.net/apidocs/overview-summary.html


public class QuestLog extends KeyedChainedHashTable280<String, QuestLogEntry> {

	public QuestLog() {
		super();
	}
	
	/**
	 * Obtain an array of the keys (quest names) from the quest log.  There is 
	 * no expectation of any particular ordering of the keys.
	 * 
	 * @return The array of keys (quest names) from the quest log.
	 */
	public String[] keys() {
		//Initialize the String array to be able to hold the number of elements in the list
		String[] keyList = new String[this.count()];

		//Loop through each index of the array, adding each found key to the array
		this.goFirst();
		for(int i = 0; i < this.count(); i++){
			keyList[i] = this.itemKey();
			this.goForth();
		}

		//Sort the array of keys alphabetically before returning
		Arrays.sort(keyList);
		return keyList;
	}
	
	/**
	 * Format the quest log as a string which displays the quests in the log in 
	 * alphabetical order by name.
	 * 
	 * @return A nicely formatted quest log.
	 */
	public String toString() {
		//Get string of keys, which are already sorted
		String[] keys = this.keys();
		String result = "";

		//For each key in the String, get the QuestLogEntry that it matches, and then convert it to a String and add to result
		for(int i = 0; i < keys.length; i++){
			this.search(keys[i]);
			result += this.item().toString() + "\n";
		}

		return result;
	}
	
	/**
	 * Obtain the quest with name k, while simultaneously returning the number of
	 * items examined while searching for the quest.
	 * @param k Name of the quest to obtain.
	 * @return A pair in which the first item is the QuestLogEntry for the quest named k, and the
	 *         second item is the number of items examined during the search for the quest named k.
	 *         Note: if no quest named k is found, then the first item of the pair should be null.
	 */
	public Pair280<QuestLogEntry, Integer> obtainWithCount(String k) {

		int examined = 0;
		int location = hashPos(k);

		//Get the list stored in the index mathcing the hash value for the key
		LinkedList280<QuestLogEntry> arrayPosition = hashArray[location];

		//From the start of the list returned, go to the start of it and then loop through until either matching key is found or reach end of list
		arrayPosition.goFirst();
		while(arrayPosition.itemExists()){
			examined++;
			if(arrayPosition.item().key().equals(k)) return new Pair280<QuestLogEntry, Integer>(arrayPosition.item(), examined);
			arrayPosition.goForth();
		}

		//If reached here, the item was not found
		return new Pair280<QuestLogEntry, Integer>(null, examined);
	}
	
	
	public static void main(String args[])  {
		// Make a new Quest Log
		QuestLog hashQuestLog = new QuestLog();
		
		// Make a new ordered binary lib280.tree.
		OrderedSimpleTree280<QuestLogEntry> treeQuestLog =
				new OrderedSimpleTree280<QuestLogEntry>();
		
		
		// Read the quest data from a CSV (comma-separated value) file.
		// To change the file read in, edit the argument to the FileReader constructor.
		CSVReader inFile;
		try {
			//input filename on the next line - path must be relative to the working directory reported above.
			inFile = new CSVReader(new FileReader("C:\\Users\\Corbin\\Documents\\Comp Sci\\Projects\\CMPT280\\QuestLog-Template\\QuestLog-Template\\quests100000.csv"));
		} catch (FileNotFoundException e) {
			System.out.println("Error: File not found.");
			return;
		}
		
		String[] nextQuest;
		try {
			// Read a row of data from the CSV file
			while ((nextQuest = inFile.readNext()) != null) {
				// If the read succeeded, nextQuest is an array of strings containing the data from
				// each field in a row of the CSV file.  The first field is the quest name,
				// the second field is the quest region, and the next two are the recommended
				// minimum and maximum level, which we convert to integers before passing them to the
				// constructor of a QuestLogEntry object.
				QuestLogEntry newEntry = new QuestLogEntry(nextQuest[0], nextQuest[1], 
						Integer.parseInt(nextQuest[2]), Integer.parseInt(nextQuest[3]));
				// Insert the new quest log entry into the quest log.
				hashQuestLog.insert(newEntry);
				treeQuestLog.insert(newEntry);
			}
		} catch (IOException e) {
			System.out.println("Something bad happened while reading the quest information.");
			e.printStackTrace();
		}
		
		// Print out the hashed quest log's quests in alphabetical order.
		// COMMENT THIS OUT when you're testing the file with 100,000 quests.  It takes way too long.
		//System.out.println(hashQuestLog);
		
		// Print out the lib280.tree quest log's quests in alphabetical order.
		// COMMENT THIS OUT when you're testing the file with 100,000 quests.  It takes way too long.
	    //System.out.println(treeQuestLog.toStringInorder());
		

		//Print the average number of items examined to find the object in the hash table
	    String[] keys = hashQuestLog.keys();
		double hashExamined = 0;
		for(int i = 0; i < keys.length; i++){
			hashExamined += hashQuestLog.obtainWithCount(keys[i]).secondItem();
		}
		System.out.println("Avg. # of items examined per query in the hashed quest log with " + keys.length + " entries: " + hashExamined/keys.length);

		//Print the average number of items examined to find the object in the ordered tree
		double treeExamined = 0;
		for(int i = 0; i < keys.length; i++){
			treeExamined += treeQuestLog.searchCount(hashQuestLog.obtain(keys[i]));
		}
		System.out.println("Avg. # of items examined per query in the tree quest log with + " + keys.length + " entries: " + treeExamined/keys.length);


	}
	
	
}
