//Corbin Knipfel, crk909, 11232884, CMPT 270

package gui;

import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

import commands.DropDoctor;
import commands.AssignDoctor;
import containers.PatientMapAccess;
import entities.Doctor;
import entities.Surgeon;

/**
 * The panel to display the information of a doctor, and accept operations on them.
 * Contains a button to create a Doctor-Patient association with a patient, a textField that when
 * enter is pressed with the health number of one of the doctors patients, the window to view their
 * information and do operations on them, a button to remove a Doctor-Patient association between
 * the specified patient and the doctor, and a button to exit
 */
public class DoctorPanel extends JPanel {
    /**
     * Create the panel to display the doctor's information and accept operations on the doctor.
     *
     * @param doctor the doctor whose information is to be displayed and on whom operations can be
     *        done
     */
    public DoctorPanel(Doctor doctor) {
        /*
         * The creation of the panel is placed in another method as it needs to be invoked whenever
         * the doctor information of the patient is changed.
         */
        build(doctor);
    }

    /**
     * Fill in the panel to display the doctor's information and accept operations on the doctor.
     * Contains a button to create a Doctor-Patient association with a patient, a textField that when
     * enter is pressed with the health number of one of the doctors patients, the window to view their
     * information and do operations on them, a button to remove a Doctor-Patient association between
     * the specified patient and the doctor, and a button to exit
     *
     * @param doctor the doctor whose information is to be displayed and on whom operations can be
     * done
     */
    private void build(Doctor doctor) {
        setLayout(new BoxLayout(this, BoxLayout.PAGE_AXIS));
        JLabel name = new JLabel("Name: " + doctor.getName());
        name.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(name);
        add(Box.createVerticalGlue());
        if(doctor instanceof Surgeon) {
            JLabel specialty = new JLabel("Specialty: Surgeon");
            specialty.setAlignmentX(Component.CENTER_ALIGNMENT);
            add(specialty);
        }

        // add an empty panel for spacing
        JPanel emptyPanel = new JPanel();
        add(emptyPanel);
        emptyPanel.setAlignmentX(Component.LEFT_ALIGNMENT);


        //Add button to create a Doctor-Patient association with a patient
        JPanel addPatientPanel = addPatientPanel(doctor);
        add(addPatientPanel);
        addPatientPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        addPatientPanel.setMaximumSize(addPatientPanel.getPreferredSize());
        add(Box.createVerticalGlue());

        //Add a button to access a patient of the doctor
        JPanel showPatientPanel = showPatientPanel(doctor);
        add(showPatientPanel);
        showPatientPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        showPatientPanel.setMaximumSize(showPatientPanel.getPreferredSize());
        add(Box.createVerticalGlue());

        //Add a button to remove a patient from doctors list of patients
        JPanel removePatientPanel = removePatientPanel(doctor);
        add(removePatientPanel);
        removePatientPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        removePatientPanel.setMaximumSize(removePatientPanel.getPreferredSize());
        add(Box.createVerticalGlue());

        //add a button to close the window
        add(new JLabel("  ")); // blank line in the panel for spacing
        final JButton exitButton = new JButton("Exit");
        add(exitButton);
        exitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                exitButton.getTopLevelAncestor().setVisible(false);
            }
        });
    }


    /**
     * A panel to get a display of a specific patient of a doctor. Contains a textField
     * to enter the number of a patient and a button to submit it
     *
     * @param doctor the doctor to look in patients for
     * @return a panel to type the health number of the patient into
     */
    private JPanel showPatientPanel(Doctor doctor) {
        JPanel showPatientPanel = new JPanel();
        showPatientPanel.add(new JLabel("Get Patient"));
        final JTextField textField = new JTextField(10);
        showPatientPanel.add(textField);
        JButton submitButton = new JButton("Show Patient");
        showPatientPanel.add(submitButton);
        submitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                String valueAsString = textField.getText();
                int healthNum = -1;
                if (valueAsString != null && valueAsString.length() > 0) {
                    try {
                        healthNum = Integer.parseInt(valueAsString);
                    } catch (NumberFormatException e) {
                        textField.setText("Not int: " + textField.getText());
                        textField.revalidate();
                        return;
                    }
                    if(!doctor.hasPatient(healthNum)) {
                        textField.setText("Not assigned to patient: " + textField.getText());
                        return;
                    }
                    PatientFrame frame = null;
                    try {
                        frame = new PatientFrame(healthNum);
                    } catch (RuntimeException e) {
                        textField.setText("Invalid id: " + textField.getText());
                        textField.revalidate();
                        return;
                    }
                    frame.setLocation(300, 300);
                    frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
                    frame.setVisible(true);
                    textField.setText("");
                    textField.revalidate();
                } else {
                    textField.setText("Empty field: " + textField.getText());
                    textField.revalidate();
                }
            }
        });

        return showPatientPanel;
    }

    /**
     * A panel to add a doctor-patient association for this doctor. The panel contains a textField to enter
     * the health number of the patient and a button to submit
     *
     * @param doctor the current doctor
     * @return a panel to associate a new patient with this doctor
     */
    private JPanel addPatientPanel(Doctor doctor) {
        JPanel addPatientPanel = new JPanel();
        addPatientPanel.add(new JLabel("Patient to add"));
        final JTextField textField = new JTextField(10);
        addPatientPanel.add(textField);
        JButton submitButton = new JButton("Add Patient");
        addPatientPanel.add(submitButton);
        submitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                String valueAsString = textField.getText();
                int healthNum = -1;
                if (valueAsString != null && valueAsString.length() > 0) {
                    try {
                        healthNum = Integer.parseInt(valueAsString);
                    } catch (NumberFormatException e) {
                        textField.setText("Not int: " + textField.getText());
                        textField.revalidate();
                        return;
                    }
                }
                if(doctor.hasPatient(healthNum)){
                    textField.setText("Has Patient: "+ textField.getText());
                }
                if(PatientMapAccess.dictionary().containsKey(healthNum)){
                    AssignDoctor addAssoc = new AssignDoctor();
                    addAssoc.assignDoctor(doctor.getName(), healthNum);
                    if (addAssoc.wasSuccessful()){
                        removeAll();
                        build(doctor);
                        revalidate();
                    }
                    else{
                        JOptionPane.showMessageDialog(DoctorPanel.this, addAssoc.getErrorMessage());
                    }
                }
                else{
                    textField.setText("No Patient: " + textField.getText());
                }
            }
        });
        return addPatientPanel;
    }

    /**
     * Drops the association between the doctor and the patient number stored in the
     * textField accompanying the button. If the patient does not exist, or there is no
     * association between the patient and doctor, an appropriate message is shown
     *
     * @param doctor The doctor to be used in dropping the association
     * @return a panel to enter the health number of a patient to have association with doctor dropped
     */
    private JPanel removePatientPanel(Doctor doctor) {
        JPanel removePatientPanel = new JPanel();
        removePatientPanel.add(new JLabel("Remove Patient"));
        final JTextField textField = new JTextField(10);
        removePatientPanel.add(textField);
        JButton submitButton = new JButton("Remove Patient");
        removePatientPanel.add(submitButton);
        submitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                String valueAsString = textField.getText();
                int healthNum = -1;
                if (valueAsString != null && valueAsString.length() > 0) {
                    try {
                        healthNum = Integer.parseInt(valueAsString);
                    } catch (NumberFormatException e) {
                        textField.setText("Not int: " + textField.getText());
                        textField.revalidate();
                        return;
                    }
                }
                if (doctor.hasPatient(healthNum)) {
                    DropDoctor dropAssoc = new DropDoctor();
                    dropAssoc.dropAssociation(doctor.getName(), healthNum);
                    if(dropAssoc.wasSuccessful()){
                        removeAll();
                        build(doctor);
                        revalidate();
                    }
                    else{
                        textField.setText("No Patient: " + textField.getText());
                    }
                }
                else{
                    textField.setText("Not associated: " + textField.getText());
                }
            }
        });
        return removePatientPanel;
    }

    public static final long serialVersionUID = 1;
}

