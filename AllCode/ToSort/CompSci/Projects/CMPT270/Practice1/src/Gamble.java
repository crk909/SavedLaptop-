import java.util.Random;
public class Gamble {
    double cash;
    double goal;
    double winProb;
    float winCheck;
    int bets = 0;

    public Gamble(double c, double g, double winP){
        Random rnd = new Random();
        cash = c;
        goal = g;
        winProb = winP;

        while(cash>0 && cash<goal){
            bets += 1;
            winCheck = rnd.nextFloat();
            if(winProb<=winCheck) cash += 1;
            else cash -= 1;
        }

    }
}
