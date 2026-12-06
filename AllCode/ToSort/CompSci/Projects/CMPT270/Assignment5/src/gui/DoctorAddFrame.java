//Corbin Knipfel, crk909, 11232884, CMPT 270

package gui;

import javax.swing.*;


/**
 * The frame for the window to enter information for a new doctor
 */
public class DoctorAddFrame extends JFrame{
    /** The standard width for the frame. */
    public static final int DEFAULT_WIDTH = 350;

    /** The standard height for the frame. */
    public static final int DEFAULT_HEIGHT = 200;

    /**
     * Create the frame to create a new doctor.
     */
    public DoctorAddFrame() {
        setTitle("Doctor Addition");
        setSize(DEFAULT_WIDTH, DEFAULT_HEIGHT);
        DoctorAddPanel panel = new DoctorAddPanel();
        add(panel);
    }

    public static final long serialVersionUID = 1;
}
