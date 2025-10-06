import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

// Custom exception
class InvalidLoginException extends Exception {
    public String toString() {
        return "Incorrect username or password!";
    }
}

class FrameLogin extends JFrame implements ActionListener {
    JLabel l1, l2;
    JTextField t1, t2;
    JButton b1, b2;
    static int count = 0;

    FrameLogin() {
        setSize(300, 200);
        setTitle("Login Screen");
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        l1 = new JLabel("Username:");
        l2 = new JLabel("Password:");
        t1 = new JTextField(15);
        t2 = new JTextField(15);
        b1 = new JButton("Login");
        b2 = new JButton("Clear");

        add(l1); add(t1);
        add(l2); add(t2);
        add(b1); add(b2);

        b1.addActionListener(this);
        b2.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b2) {  // Clear button
            t1.setText("");
            t2.setText("");
            return;
        }

        try {
            String user = t1.getText();
            String pass = t2.getText();

            if (!user.equals(pass)) {
                count++;
                if (count >= 3) {
                    JOptionPane.showMessageDialog(this, "3 Attempts Over! Exiting...");
                    System.exit(0);
                }
                throw new InvalidLoginException();
            } else {
                JOptionPane.showMessageDialog(this, "Login Successful!");
            }
        } catch (InvalidLoginException ex) {
            JOptionPane.showMessageDialog(this, ex.toString());
        }
    }
}

// Main class
public class slip4q2 {
    public static void main(String[] args) {
        new FrameLogin();
    }
}
