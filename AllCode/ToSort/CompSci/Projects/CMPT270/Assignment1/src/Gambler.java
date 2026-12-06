//Corbin Knipfel, crk909, 11232884, CMPT 270

/**
 * Runs a gambling simulation many times to find how many bets it takes to either double or lose all money on average
 */
public class Gambler {
    public static void main(String[] args){
        double trials = 20;
        int stake = 100;
        double wins = 0;
        double totalBets = 0;
        for(int i = 0; i < trials; i++) {
            int[] result = playGame(stake);
            System.out.println("stake = " + result[0] + " bets = " + result[1]);
            totalBets += result[1];
            if (result[0] == 200) wins += 1;
        }
        System.out.println("average success = " + (wins/trials));
        System.out.println("average bets = " + (totalBets/trials));

    }

    /**
     * Plays a 50/50 gambling game until either out of initial money or doubled money
     * @param stake: An integer that is the startng amount of money
     * @return Returns an int array containing the remaining money (either double or zero), and the number of bets it took to get to that number
     */
    private static int[] playGame(int stake) {
        int bets = 0;
        while (stake > 0 && stake < stake*2) {
            double play = Math.round(Math.random());
            if (play == 1) stake++;
            else stake--;
            bets++;
        }
        return new int[] {stake, bets};
    }
}
