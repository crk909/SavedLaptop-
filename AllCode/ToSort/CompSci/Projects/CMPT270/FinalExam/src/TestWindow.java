import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TestWindow extends JFrame {
    int curCount = 0;
    static JPanel panel;

    public TestWindow() {
        setSize(200, 200);
        setTitle("Counting by 1");
        panel = makePanel();
    }

    public static void main(String[] args){
        TestWindow win = new TestWindow();
        win.setVisible(true);
    }

    public JPanel makePanel(){
        JPanel newPanel = new JPanel();
        newPanel.setLayout(new BoxLayout(this, BoxLayout.PAGE_AXIS));
        newPanel.add(Box.createVerticalGlue());
        JTextField countField = new JTextField(curCount);
        newPanel.add(countField);
        JButton increment = new JButton("+1");
        newPanel.add(increment);
        increment.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                curCount++;
            }
        });
        return newPanel;
    }
}
