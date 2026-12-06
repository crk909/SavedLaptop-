//Corbin Knipfel, crk909, 11232884, CMPT 270

package gui;

import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JTextArea;
import javax.swing.JPanel;

import commands.NewDoctor;

/**
 * The panel to obtain data for the addition of a Doctor. Contains a field for entering the
 * Doctors name, a text field to enter y if the Doctor is to be a Surgeon. There is also a
 * button to submit information and create a doctor with it.
 */
public class DoctorAddPanel extends JPanel{

    /**
     * A text area to be used to display an error if one should occur.
     */
    JTextArea error = null;

    /**
     * A panel for the entry of the name of a new Doctor.
     */
    ValueEntryPanel namePanel;

    /**
     * A panel for entering 'y' (or a string beginning with 'y') if the Doctor is a Surgeon
     */
    ValueEntryPanel surgeonPanel;

    public DoctorAddPanel() {
        setLayout(new BoxLayout(this, BoxLayout.PAGE_AXIS));
        add(Box.createVerticalGlue());

        // add a panel with the field for the entry of the doctor
        namePanel = new ValueEntryPanel("name");
        namePanel.setMaximumSize(namePanel.getPreferredSize());
        add(namePanel);
        namePanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(Box.createVerticalGlue());

        // add a panel with the field for entering if the doctor is a surgeon
        surgeonPanel = new ValueEntryPanel("Type y if Doctor is a Surgeon");
        surgeonPanel.setMaximumSize(surgeonPanel.getPreferredSize());
        add(surgeonPanel);
        surgeonPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(Box.createVerticalGlue());

        // add a button to submit the information and create the patient as a Surgeon
        JButton submitSurgeonButton = new JButton("Submit Doctor");
        submitSurgeonButton.setMaximumSize(submitSurgeonButton.getPreferredSize());
        add(submitSurgeonButton);
        submitSurgeonButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        submitSurgeonButton.addActionListener(new SubmitListener());
        add(Box.createVerticalGlue());
    }


    /**
     * The class listening for the press of the submit button. It accesses the name and the entry
     * specifying if they are a surgeon or not, and uses them to add a new Doctor to the system.
     */
    private class SubmitListener implements ActionListener {
        /**
         * When the submit button is pressed, access the name and specialty, and use
         * them to add a new Doctor to the system.
         */
        public void actionPerformed(ActionEvent event) {
            if (error != null) {
                // remove error from the previous submission
                remove(error);
                error = null;
            }
            String name = namePanel.getValueAsString();
            boolean isSurgeon = false;
            if ('y' == (surgeonPanel.getValueAsString().charAt(0))){
                isSurgeon = true;
            }
            NewDoctor newDoctor = new NewDoctor();
            newDoctor.addDoctor(name, isSurgeon);
            if (newDoctor.wasSuccessful()) {
                getTopLevelAncestor().setVisible(false);
            } else {
                //Displays errors and allows for resubmission
                error = new JTextArea(SplitString.at(newDoctor.getErrorMessage(), 40));
                error.setMaximumSize(error.getPreferredSize());
                add(error);
                error.setAlignmentX(Component.CENTER_ALIGNMENT);
                add(Box.createVerticalGlue());
                revalidate();
            }
        }
    }

    public static final long serialVersionUID = 1;
}
