/* Write a program to design a screen using AWT/Swing that shows a menu bar */

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class Window extends JFrame {
    JMenuBar bar;
    JMenu m1, m2, m3;
    JMenuItem i1, i2, i3, i4, i5;

    Window() {
        setSize(400, 300);
        setTitle("Java AWT Example");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        // Create Menu Bar
        bar = new JMenuBar();
        setJMenuBar(bar);

        // Create Menus
        m1 = new JMenu("File");
        m2 = new JMenu("Edit");
        m3 = new JMenu("About");

        // Create Menu Items
        i1 = new JMenuItem("New (Ctrl+N)");
        i2 = new JMenuItem("Open");
        i3 = new JMenuItem("Save");
        i4 = new JMenuItem("Show About");
        i5 = new JMenuItem("Exit");

        // Add Menus to MenuBar
        bar.add(m1);
        bar.add(m2);
        bar.add(m3);

        // Add Menu Items to "File" Menu
        m1.add(i1);
        m1.add(i2);
        m1.add(i3);
        m1.addSeparator(); // adds a line between items
        m1.add(i4);
        m1.add(i5);

        // Action for Exit
        i5.addActionListener(e -> System.exit(0));

        setVisible(true);
    }
}

public class slip16q2 {
    public static void main(String[] args) {
        new Window();
    }
}
