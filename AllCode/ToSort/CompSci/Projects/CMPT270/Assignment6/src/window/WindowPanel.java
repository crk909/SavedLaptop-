package window;

import model.GameInfoProvider;
import model.GameObserver;
import util.PropertiesDiskStorage;
import view.GraphicsPanel;

import java.awt.*;

/**
 * The Panel for displaying extra information about the game
 * Displays an image of the invader that moves its arms whenever an invader is killed
 * Also displays the number of invaders that are currently alive in the game
 */
public class WindowPanel extends GraphicsPanel implements GameObserver {

    /** The GameInfoProvider to get the information about the game from */
    private GameInfoProvider game;

    /** The amount of invaders when it was last checked */
    private int numInvaders;

    /** The amount of invaders in the current game tick*/
    private int nextNumInvaders;

    /** Boolean that is toggled when the amount of invaders changes */
    private boolean isArmsUp;

    /** String to hold the location of the invader with their arms raised */
    private String invader1;

    /** String to hold the location of the invader with their arms lowered */
    private String invader2;


    /**
     * Creates the panel and sets up instance variables
     * @param game GameInfoProvider that will be used to get information from the game
     */
    public WindowPanel(GameInfoProvider game){
        this.game = game;
        numInvaders = game.getInvaderCount();
        invader1 = PropertiesDiskStorage.getInstance().getProperties("invader").get(0);
        invader2 = PropertiesDiskStorage.getInstance().getProperties("invader").get(1);
        isArmsUp = true;
    }

    /**
     * Called whenever something in the game is changed.
     * Calls for paintComponent function to be run again
     */
    public void gameChanged() {
        repaint();
    }

    /**
     * Draws the panel to display the extra information
     * Sets up a font and displays the appropriate invader image
     * Calls for the Invader count to be shown as a string on the frame
     * @param g The graphics to be passed in for the drawing of the panel
     */
    public void paintComponent(Graphics g){
        super.paintComponent(g);

        //Casts g to Graphics2D
        Graphics2D myGraphics = (Graphics2D) g;
        myGraphics.setPaint(Color.GREEN);

        setBackground(Color.BLACK);

        //Gets the new number of invaders and displays it
        nextNumInvaders = game.getInvaderCount();
        drawInvaderCount(nextNumInvaders, myGraphics);

        //If the number of invaders has changed, alternate between raised and lowered arms
        if(nextNumInvaders != numInvaders){
            isArmsUp = !isArmsUp;
            numInvaders = nextNumInvaders;
        }

        //Displays image of invader with proper arm placement based on isArmsUp value
        if(isArmsUp){
            drawImage(120,40, 50,50, invader1, myGraphics);
        }
        else{
            drawImage(120,40, 50,50, invader2, myGraphics);
        }

    }

    /**
     * Displays the string for the invader's count to the panel
     * @param countInvaders The amount of invaders remaining
     * @param g The Graphics2D to use for the font
     */
    public void drawInvaderCount(int countInvaders, Graphics2D g) {
            drawString(40, 20, "Number of Invaders: " + countInvaders, GraphicsPanel.REG_FONT_SIZE, g);
    }
}
