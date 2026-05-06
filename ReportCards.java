package mahadev;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class ReportCards extends JFrame {

    // 1. Declare components at the class level
    JPanel jp = new JPanel();
    JLabel lname = new JLabel("Enter Name:");
    JTextField tname = new JTextField(20);
    JLabel lMath = new JLabel("Enter Math Marks:");
    JTextField tMath = new JTextField(20);
    JLabel lScience = new JLabel("Enter Science Marks:");
    JTextField tScience = new JTextField(20);
    JLabel lEnglish = new JLabel("Enter English Marks:");
    JTextField tEnglish = new JTextField(20);
    JButton bsubmit = new JButton("Submit");

    public ReportCards() {
        // 2. Set Layout and Add components
        jp.setLayout(new GridLayout(5, 2, 5, 5));
        jp.add(lname);
        jp.add(tname);
        jp.add(lMath);
        jp.add(tMath);
        jp.add(lScience);
        jp.add(tScience);
        jp.add(lEnglish);
        jp.add(tEnglish);
        jp.add(new JLabel("")); // Spacer
        jp.add(bsubmit);

        add(jp);

        // 3. Action Listener Logic
        bsubmit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent arg0) {
                try {
                    String name = tname.getText();
                    int m = Integer.parseInt(tMath.getText());
                    int s = Integer.parseInt(tScience.getText());
                    int e = Integer.parseInt(tEnglish.getText());

                    float avg = (m + s + e) / 3.0f;

                    // Result popup
                    JOptionPane.showMessageDialog(null, "Student: " + name + "\nAverage: " + avg);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error: Please enter numbers only.");
                }
            }
        });

        // 4. Frame settings
        setTitle("Report Card System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(350, 250);
        setVisible(true);
    }

    // 5. Main Method (Ensure it is inside the last closing brace)
    public static void main(String[] args) {
        new ReportCards();
    }
}