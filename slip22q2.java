/*Write a program that handles all mouse events and shows the event name at the center of the 
Window, red in color when a mouse event is fired. (Use adapter classes). */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// MouseAdapter subclass
class MyAdapter extends MouseAdapter {
    JLabel label;

    // constructor to connect label with adapter
    MyAdapter(JLabel label) {
        this.label = label;
    }

    public void mouseClicked(MouseEvent e) {
        label.setText("Mouse Clicked");
        label.setForeground(Color.RED);
    }

    public void mousePressed(MouseEvent e) {
        label.setText("Mouse Pressed");
        label.setForeground(Color.RED);
    }

    public void mouseReleased(MouseEvent e) {
        label.setText("Mouse Released");
        label.setForeground(Color.RED);
    }

    public void mouseEntered(MouseEvent e) {
        label.setText("Mouse Entered");
        label.setForeground(Color.RED);
    }

    public void mouseExited(MouseEvent e) {
        label.setText("Mouse Exited");
        label.setForeground(Color.RED);
    }
}

// Main window class
class WINDOW extends JFrame {
    JLabel label;

    WINDOW() {
        setTitle("Mouse Adapter Example");
        setSize(400, 300);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create label at center
        label = new JLabel("Perform Mouse Events", SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 20));
        add(label, BorderLayout.CENTER);

        // Add Mouse Listener (adapter)
        addMouseListener(new MyAdapter(label));

        setVisible(true);
    }
}

// Main class
class slip22q2 {
    public static void main(String[] args) {
        new WINDOW();
    }
}
