/* Write a program to implement Border Layout Manager */

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class Window extends JFrame implements ActionListener {
    JLabel l1, l2;
    JTextField t1;
    JButton b1;

    Window() {
        setTitle("Border Layout Example");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10)); // with gaps between components

        // Components
        l1 = new JLabel("BORDER LAYOUT DEMO", JLabel.CENTER);
        t1 = new JTextField("Enter text here");
        b1 = new JButton("Click Me");
        l2 = new JLabel("Center Area", JLabel.CENTER);

        // Add components to different regions
        add(l1, BorderLayout.NORTH);
        add(t1, BorderLayout.WEST);
        add(b1, BorderLayout.SOUTH);
        add(l2, BorderLayout.CENTER);
        add(new JLabel("Right Side", JLabel.CENTER), BorderLayout.EAST);

        // Add listener
        b1.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        JOptionPane.showMessageDialog(this, "Button Pressed!");
        System.exit(0);
    }
}

public class slip18q1 {
    public static void main(String[] args) {
        new Window();
    }
}
