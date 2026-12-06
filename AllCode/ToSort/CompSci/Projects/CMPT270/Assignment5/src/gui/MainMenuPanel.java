//Corbin Knipfel, crk909, 11232884, CMPT 270

package gui;

import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;


/**
 * Creates the panel that appears at the main menu
 * There is a button to bring up patient operations, one to bring up doctor operations,
 * one to display the information of the ward and one to close the project
 */
public class MainMenuPanel extends JPanel {

    /**
     * Create the panel that is the main menu for the system
     * There is a button to bring up patient operations, one to bring up doctor operations,
     * one to display the information of the ward and one to close the project
     */
    public MainMenuPanel(){
        setLayout(new BoxLayout(this, BoxLayout.PAGE_AXIS));
        add(Box.createVerticalGlue());

        //Creates button to bring up Patient Operations
        JButton patientOpsButton = new JButton("Go to Patient Operations");
        patientOpsButton.setMaximumSize(patientOpsButton.getPreferredSize());
        add(patientOpsButton);
        patientOpsButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        patientOpsButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent actionEvent) {
                PatientOpsFrame frame = new PatientOpsFrame();
                frame.setLocation(300, 300);
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setVisible(true);
            }
        });
        add(Box.createVerticalGlue());

        //Creates a button to bring up Doctor Operations
        JButton doctorOpsButton = new JButton("Go to Doctor operations");
        doctorOpsButton.setMaximumSize(doctorOpsButton.getPreferredSize());
        add(doctorOpsButton);
        doctorOpsButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        doctorOpsButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent actionEvent) {
                DoctorOpsFrame frame = new DoctorOpsFrame(); // Used for assign5 */
                frame.setLocation(300, 300);
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setVisible(true);
            }
        });
        add(Box.createVerticalGlue());


        //Creates Button to display the information of the ward
        JButton showWardButton = new JButton("Show Ward Information");
        showWardButton.setMaximumSize(showWardButton.getPreferredSize());
        add(showWardButton);
        showWardButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        showWardButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent actionEvent) {
                WardFrame frame = new WardFrame(); // Used for assign5 */
                frame.setLocation(300, 300);
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setVisible(true);
            }
        });
        add(Box.createVerticalGlue());

        //Creates a Button to exit the Program
        JButton exitProjectButton = new JButton("Exit Project");
        exitProjectButton.setMaximumSize(exitProjectButton.getPreferredSize());
        add(exitProjectButton);
        exitProjectButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        exitProjectButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent actionEvent) {
                exitProjectButton.getTopLevelAncestor().setVisible(false);
            }
        });
        add(Box.createVerticalGlue());
    }

    public static final long serialVersionUID = 1;
}
