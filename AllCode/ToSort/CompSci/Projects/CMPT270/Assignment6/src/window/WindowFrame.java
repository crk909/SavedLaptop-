package window;

import model.GameInfoProvider;
import javax.swing.*;

/**
 * A frame for holding the panel that will display the extra game information
 * This extra game information consists of an image of an invader and the number of them remaining
 */
public class WindowFrame extends JFrame {

    /** The standard width for the frame. */
    private static final int DEFAULT_WIDTH = 300;

    /** The standard height for the frame. */
    private static final int DEFAULT_HEIGHT = 150;

    /**
     * Initialize the frame to hold the extra information panel
     * Creates the panel as well and adds it as an observer to the game
     * @param game The GameInfoProvider to be passed to the panel
     */
    public WindowFrame(GameInfoProvider game){
        // Creates the settings for the frame
        setTitle("Extra Information");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocation(800,0);
        setSize(DEFAULT_WIDTH,DEFAULT_HEIGHT);

        WindowPanel panel = new WindowPanel(game);

        // Makes the panel an observer for the space invaders game
        game.addObserver(panel);
        add(panel);
        setVisible(true);
    }
}
