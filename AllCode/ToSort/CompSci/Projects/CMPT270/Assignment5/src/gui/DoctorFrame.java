//Corbin Knipfel, crk909, 11232884, CMPT 270

package gui;

import containers.DoctorMapAccess;
import entities.Doctor;

import javax.swing.*;

/**
 * Frame for the window to display the information for a Doctor
 */
public class DoctorFrame extends JFrame {

    /** The standard width for the frame. */
    public static final int DEFAULT_WIDTH = 350;

    /** The standard height for the frame. */
    public static final int DEFAULT_HEIGHT = 400;

    /**
     * Create the frame to display the information for a doctor.
     *
     * @param name the name of the doctor
     * @precond name is the name of an existing doctor
     */
    public DoctorFrame(String name) {
        Doctor doctor = DoctorMapAccess.dictionary().get(name);
        if (doctor != null) {
            setTitle(doctor.getName() + " (" + name + ")");
            setSize(DEFAULT_WIDTH, DEFAULT_HEIGHT);
            DoctorPanel panel = new DoctorPanel(doctor);
            add(panel);
        } else
            throw new RuntimeException("Invalid name :" + name);
    }

    public static final long serialVersionUID = 1;
}
