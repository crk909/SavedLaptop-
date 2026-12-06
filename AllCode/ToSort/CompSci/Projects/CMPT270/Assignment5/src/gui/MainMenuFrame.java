//Corbin Knipfel, crk909, 11232884, CMPT 270

package gui;

import javax.swing.JFrame;

/**
 * The frame to let the user select which area of the ward to work with
 */
public class MainMenuFrame extends JFrame{
    /** The standard width for the frame. */
    public static final int DEFAULT_WIDTH = 350;

    /** The standard height for the frame. */
    public static final int DEFAULT_HEIGHT = 200;

    /**
     * Creates the frame and calls for the panel to be made
     */
    public MainMenuFrame(){
        setTitle("Main Menu");
        setSize(DEFAULT_WIDTH, DEFAULT_HEIGHT);
        MainMenuPanel panel = new MainMenuPanel();
        add(panel);
    }

    public static final long serialVersionUID = 1;
}
