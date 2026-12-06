//Corbin Knipfel, crk909, 11232884

import java.io.FileNotFoundException;
import java.io.File;
import java.util.LinkedList;
import java.util.Scanner;
import lib280.list.LinkedList280;

public class PerformanceByRank {

    public static LinkedList280<Crew> readCrewData(String path) {
        Scanner infile = null;

        try {
            infile = new Scanner(new File(path));
        }
        catch (FileNotFoundException e) {
            System.out.println("Error: File not found!");
        }

        // Initialize output list.
        LinkedList280<Crew> pirateCrew = new LinkedList280<Crew>();

        // While there is more stuff to read...
        while(infile.hasNext()) {
            // Read the three values for a Crew record
            int rank = infile.nextInt();
            double pay = infile.nextDouble();
            int sacks = infile.nextInt();

            // Create a crew object from the data
            Crew c = new Crew(rank, pay, sacks);

            // Place the new Crew instnace in the linked list.
            pirateCrew.insertFirst(c);
        }

        // Close the input file like a good citizen. :)
        infile.close();

        // Return the list of Crew objects.
        return pirateCrew;
    }


    public static void main( String args[] ) {
        // Read the data for Jack's pirate crew.

        // If you are getting a "File Not Found" error here, you may adjust the
        // path to piratecrew.txt as needed.
        LinkedList280<Crew> pirateCrew = readCrewData("A1Q1/piratecrew.txt");

        //Initializes the array of LinkedList280 as well as each LinkedList280 in the array
        LinkedList280<Crew>[] rankArray = new LinkedList280[10];
        for(int i = 0; i < 10; i++){
            LinkedList280<Crew> tempList = new LinkedList280<Crew>();
            rankArray[i] = tempList;
        }


        //For each pirate in the pirateCrew text, add it to the LinkedList280 that is in the index equal to the pirates rank
        pirateCrew.goFirst();
        while(pirateCrew.itemExists()){
            Crew nextPirate = pirateCrew.item();
            rankArray[nextPirate.rank].insert(nextPirate);
            pirateCrew.goForth();
        }

        //Gets the amount of grain for each of the ranks of pirates
        for(int i = 0; i < 10; i++){
            LinkedList280<Crew> curRank = rankArray[i];

            //Print message for case where there were no pirates of this rank
            if(curRank.isEmpty()){
                System.out.println("Jack has no pirates employed of rank " + i);
            }

            else{
                int sumGrains = 0; //Variable to count the total amount of grains paid to pirates in this rank
                double totalPay = 0.0; //Variable to count the total amount of money paid to pirates at this rank

                //Loops through the list of pirates at the current rank
                curRank.goFirst();
                while(curRank.itemExists()){
                    sumGrains += curRank.item().grainSacks;
                    totalPay += curRank.item().pay;
                    curRank.goForth();
                }
                //Output the amount pirates of this rank were per sack of grain over the year
                System.out.println("Jack's rank " + i + " crew members were paid " + totalPay/sumGrains + " guineas per sack of grain plundered");
            }
        }
    }
}


