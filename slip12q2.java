/*Write a java program that works as a simple calculator. Use a grid layout to arrange buttons for 
the digits and for the +, -, *, % operations. Add a text field to display the result. */

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class CALCULATOR extends JFrame implements ActionListener
{
	JTextField t1;
	JButton b0,b1,b2,b3,b4,b5,b6,b7,b8,b9,a,s,m,d,e,dot;
	String op="";
	float n1,n2,res;
	CALCULATOR()
	{
		setSize(200,200);
		setVisible(true);
		setLayout(new FlowLayout());
		
		setTitle("SIMPLE CALCULATOR");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		t1=new JTextField(20);
		add(t1);
		b0=new JButton("0");
		b1=new JButton("1");
		b2=new JButton("2");
		b3=new JButton("3");
		b4=new JButton("4");
		b5=new JButton("5");
		b6=new JButton("6");
		b7=new JButton("7");
		b8=new JButton("8");
		b9=new JButton("9");
		a=new JButton("+");
		s=new JButton("-");
		m=new JButton("*");
		d=new JButton("/");
		dot=new JButton(".");
		e=new JButton("=");
		
		add(b1);
		add(b2);
		add(b3);
		add(a);
		add(b4);
		add(b5);
		add(b6);
		add(s);
		add(b7);
		add(b8);
		add(b9);
		add(m);
		add(b0);
		add(dot);
		add(e);
		add(d);
		b1.addActionListener(this);
		b2.addActionListener(this);
		b3.addActionListener(this);
		b4.addActionListener(this);
		b5.addActionListener(this);
		b6.addActionListener(this);
		b7.addActionListener(this);
		b8.addActionListener(this);
		b9.addActionListener(this);				
		b0.addActionListener(this);
		a.addActionListener(this);
		s.addActionListener(this);
		m.addActionListener(this);
		d.addActionListener(this);
		e.addActionListener(this);
		dot.addActionListener(this);				
	}
	public void actionPerformed(ActionEvent e)
	{
		String s=e.getActionCommand();
		if(s.equals("+") || s.equals("-") || s.equals("*") || s.equals("/") )
		{
			op=s;
			n1=Float.parseFloat(t1.getText());
			t1.setText("");
		}
		else if(s.equals("="))
		{
			n2=Float.parseFloat(t1.getText());
			if(op.equals("+"))
			{
				res=n1+n2;
			}
			if(op.equals("-"))
			{
				res=n1-n2;
			}
			if(op.equals("*"))
			{
				res=n1*n2;
			}
			if(op.equals("/"))
			{
				res=n1/n2;
			}
			t1.setText(res+"");
		}
		else
		{
			String temp=t1.getText()+s;
			t1.setText(temp);
		}
	}
	
}	

class slip12q2{
    public static void main(String arg[])
	{
		CALCULATOR c=new CALCULATOR();
	}
}
