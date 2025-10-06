/* Program that displays three concentric circles where ever the user clicks the mouse on a frame. 
The program must exit when user clicks ‘X’ on the frame. */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class WINDOW extends JFrame implements MouseListener {
    int x = -100, y = -100; // initial off-screen position

    WINDOW() {
        setSize(400, 400);
        setTitle("Concentric Circles");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        addMouseListener(this);
        setVisible(true);
    }

    public void paint(Graphics g) {
        super.paint(g); // important to clear the previous drawings
        // Draw three concentric circles
        g.setColor(Color.BLUE);
        g.fillOval(x - 30, y - 30, 60, 60); // outer
        g.setColor(Color.GREEN);
        g.fillOval(x - 20, y - 20, 40, 40); // middle
        g.setColor(Color.BLACK);
        g.fillOval(x - 10, y - 10, 20, 20); // inner
    }

    public void mouseClicked(MouseEvent e) {
        x = e.getX();
        y = e.getY();
        repaint();
    }

    public void mousePressed(MouseEvent e) {}
    public void mouseReleased(MouseEvent e) {}
    public void mouseEntered(MouseEvent e) {}
    public void mouseExited(MouseEvent e) {}
}

class slip24q2 {
    public static void main(String[] args) {
        new WINDOW();
    }
}
