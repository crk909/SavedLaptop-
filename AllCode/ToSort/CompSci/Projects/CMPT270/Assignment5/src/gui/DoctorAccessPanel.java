//Corbin Knipfel, crk909, 11232884, CMPT 270

package gui;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import javax.swing.JPanel;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

/**
 * The panel for the access of a specific doctor. It has a prompt label, and a text field for the
 * entry of the doctor's name. When the Enter key is pressed, the name entered is
 * used to create a new window with the doctor's data and operations on the doctor.
 */
public class DoctorAccessPanel extends JPanel {
    /**
     * The text field for the entry of the doctor's name.
     */
    JTextField textField;

    /**
     * Create the panel with the prompt label and text field. If the name entered is not
     * the name of a doctor, a message is displayed saying so. Otherwise, a new window
     * is created with the patient's data and operations on the patient.
     */
    public DoctorAccessPanel() {
        JLabel promptLabel = new JLabel("Access Doctor");
        add(promptLabel);
        textField = new JTextField(10);
        add(textField);
        textField.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                String chosenName = textField.getText();
                if(chosenName.length() > 0) {
                    DoctorFrame frame = null;
                    try {
                        frame = new DoctorFrame(chosenName);
                    } catch (RuntimeException e) {
                        textField.setText("Invalid name: " + textField.getText());
                        textField.revalidate();
                        return;
                    }
                    //Sets up and displays frame for the new doctor
                    frame.setLocation(300, 300);
                    frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
                    frame.setVisible(true);
                    textField.setText("");
                    textField.revalidate();
                }
                else {
                    //Runs if name field was empty
                    textField.setText("Empty field: " + textField.getText());
                    textField.revalidate();
                }
            }
        });
    }


    public static final long serialVersionUID = 1;
}
