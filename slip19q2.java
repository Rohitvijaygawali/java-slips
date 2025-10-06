/* Write a program which shows the combo box which includes list of 
   T.Y.B.Sc.(Comp. Sci) subjects. Display the selected subject in a text field. */

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class WINDOW extends JFrame implements ActionListener {
    JComboBox<String> jcb;
    JTextField t1;
    JButton b1;

    WINDOW() {
        setSize(400, 200);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("T.Y.B.Sc. (Comp. Sci) Subjects");
        setLayout(new FlowLayout());

        // Subjects in combo box
        String subjects[] = {"Operating System", "Java", "Computer Networks", "FDS", "Python"};

        jcb = new JComboBox<>(subjects);
        t1 = new JTextField(20);
        b1 = new JButton("Show Selected Subject");

        add(new JLabel("Select Subject:"));
        add(jcb);
        add(b1);
        add(new JLabel("Selected:"));
        add(t1);

        b1.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e) {
        String s = (String) jcb.getSelectedItem();
        t1.setText(s);
    }
}

public class slip19q2 {
    public static void main(String arg[]) {
        new WINDOW();
    }
}
