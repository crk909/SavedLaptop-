//Corbin Knipfel, crk909, 11232884, CMPT 270

package gui;

import containers.DoctorMapAccess;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


import java.awt.Component;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;


/**
 * Create the panel for the operations involving patients. Has a button to add a
 * new doctor, a panel to bring up information of a specific Doctor, a button to
 * display information of all doctors in the system, and a button to exit
 */
public class DoctorOpsPanel extends JPanel {

    /**
     * The panel for the operations involving patients. There is a button to add a new doctor,
     * a panel to bring up another panel with information and operations on a specific doctor.
     * There is also a button to list doctors, and a button to exit
     */
    public DoctorOpsPanel() {
        setLayout(new BoxLayout(this, BoxLayout.PAGE_AXIS));
        add(Box.createVerticalGlue());

        // add a button to add a new Doctor
        JButton addDoctorButton = new JButton("Add Doctor");
        addDoctorButton.setMaximumSize(addDoctorButton.getPreferredSize());
        add(addDoctorButton);
        addDoctorButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        addDoctorButton.addActionListener(new ActionListener() {
            //When clicked, brings up new window to add a new doctor
            public void actionPerformed(ActionEvent event) {
                DoctorAddFrame frame = new DoctorAddFrame();
                frame.setLocation(300, 300);
                frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
                frame.setVisible(true);
            }
        });
        add(Box.createVerticalGlue());

        // add a panel with a field to access a specific doctor
        DoctorAccessPanel accessPanel = new DoctorAccessPanel();
        add(accessPanel);
        add(Box.createVerticalGlue());

        //add a button to display all the doctors in the system
        JButton listAllButton = new JButton("List all");
        listAllButton.setMaximumSize(listAllButton.getPreferredSize());
        add(listAllButton);
        listAllButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        listAllButton.addActionListener(new ActionListener() {
            //Brings up a JOptionPane with information on the doctors in the system
            public void actionPerformed(ActionEvent event) {
                JOptionPane.showMessageDialog(null, DoctorMapAccess.dictionary().values());
            }
        });
        add(Box.createVerticalGlue());

        // add a button to exit from the window containing this panel
        final JButton exitButton = new JButton("Exit");
        exitButton.setMaximumSize(exitButton.getPreferredSize());
        add(exitButton);
        exitButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        exitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                exitButton.getTopLevelAncestor().setVisible(false);
            }
        });
        add(Box.createVerticalGlue());
    }

    public static final long serialVersionUID = 1;
}
