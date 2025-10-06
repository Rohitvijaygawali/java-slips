/* 
Write a Java program to design three text boxes and two buttons using Swing. 
Enter different strings in first and second textbox. 
On clicking the first button, concatenation of two strings should be displayed in third textbox. 
On clicking the second button, reverse of string should display in third textbox.
*/

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class Window extends JFrame implements ActionListener {
    JLabel l1, l2, l3;
    JTextField tb1, tb2, tb3;
    JButton b1, b2;

    Window() {
        setTitle("String Operations");
        setSize(350, 250);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Labels and TextFields
        l1 = new JLabel("String 1:");
        l2 = new JLabel("String 2:");
        l3 = new JLabel("Result:");

        tb1 = new JTextField(20);
        tb2 = new JTextField(20);
        tb3 = new JTextField(20);

        // Buttons
        b1 = new JButton("Concatenate");
        b2 = new JButton("Reverse");

        // Add components
        add(l1); add(tb1);
        add(l2); add(tb2);
        add(l3); add(tb3);
        add(b1); add(b2);

        // Add listeners
        b1.addActionListener(this);
        b2.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String s1 = tb1.getText();
        String s2 = tb2.getText();

        if (e.getSource() == b1) {
            // Concatenate
            tb3.setText(s1 + s2);
        } 
        else if (e.getSource() == b2) {
            // Reverse concatenated string
            String combined = s1 + s2;
            String reversed = new StringBuilder(combined).reverse().toString();
            tb3.setText(reversed);
        }
    }
}

public class slip17q2 {
    public static void main(String[] args) {
        new Window();
    }
}
