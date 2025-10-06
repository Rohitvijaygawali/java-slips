/*Design a screen to handle the Mouse Events such as MOUSE_MOVED 
and MOUSE_CLICKED and display the position of the Mouse_Click in a TextField.*/


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class MYWIN extends JFrame implements MouseListener
{
	JLabel l1;
	int x,y;
	MYWIN()
	{
		setSize(300,300);
		setVisible(true);
		setLayout(new FlowLayout());
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setTitle("MOUSE LISTENER");
		l1=new JLabel();
		add(l1);
		addMouseListener(this);
	}
	public void mouseClicked(MouseEvent e)
	{
		x=e.getX();
		y=e.getY();
		l1.setText("MOUSE PRESSED AT "+x+","+y);
	}
	public void mouseMoved(MouseEvent e)
	{
	}
	public void mousePressed(MouseEvent e)
	{

	}
	public void mouseEntered(MouseEvent e)
	{
	}
	public void mouseExited(MouseEvent e)
	{
	}
	public void mouseReleased(MouseEvent e)
	{
	}
	
}
class slip8q2{
    public static void main(String arg[])
	{
		MYWIN m=new MYWIN();
	}
}