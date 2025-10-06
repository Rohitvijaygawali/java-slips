/* Create the following GUI screen using appropriate layout manager. Accept the name, class, 
hobbies from the user and display the selected options in a textbox.  */

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class WINDOW extends JFrame implements ActionListener {
    JLabel l1, l2, l3;
    JTextField t1, t2;
    JRadioButton r1, r2, r3;
    JCheckBox b1, b2, b3;
    JButton b;
    ButtonGroup g1 = new ButtonGroup();

    WINDOW() {
        setSize(400, 300);
        setVisible(true);
        setTitle("GUI");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        l1 = new JLabel("Your Name:");
        add(l1);
        t1 = new JTextField(15);
        add(t1);

        l2 = new JLabel("Your Class:");
        add(l2);
        r1 = new JRadioButton("FY");
        r2 = new JRadioButton("SY");
        r3 = new JRadioButton("TY");
        g1.add(r1);
        g1.add(r2);
        g1.add(r3);
        add(r1);
        add(r2);
        add(r3);

        l3 = new JLabel("Your Hobbies:");
        add(l3);
        b1 = new JCheckBox("Music");
        b2 = new JCheckBox("Dance");
        b3 = new JCheckBox("Sports");
        add(b1);
        add(b2);
        add(b3);

        b = new JButton("SUBMIT");
        add(b);
        b.addActionListener(this);

        t2 = new JTextField(30);
        t2.setEditable(false);
        add(t2);
    }

    public void actionPerformed(ActionEvent e) {
        String name = t1.getText();
        String clss = "";
        if (r1.isSelected()) clss = "FY";
        else if (r2.isSelected()) clss = "SY";
        else if (r3.isSelected()) clss = "TY";

        String hobby = "";
        if (b1.isSelected()) hobby += "Music ";
        if (b2.isSelected()) hobby += "Dance ";
        if (b3.isSelected()) hobby += "Sports";

        t2.setText("Name: " + name + " | Class: " + clss + " | Hobbies: " + hobby);
    }

    public static void main(String arg[]) {
        new WINDOW();
    }
}
