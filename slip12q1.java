/*Write a program to create parent class College(cno, cname, caddr) and derived class 
Department(dno, dname) from College. Write a necessary methods to display College details*/

import java.util.*;
class COLLEGE
{
	int cno;
	String cname,caddr;
	void accept()
	{
		Scanner s=new Scanner(System.in);
		System.out.print("ENTER THE COLLEGE NUMBER::");
		cno=s.nextInt();
		System.out.print("ENTER THE COLLEGE NAME::");
		cname=s.next();		
		System.out.print("ENTER THE COLLEGE ADDRESS::");
		caddr=s.next();		
	}
	void display()
	{
		System.out.println("COLLEGE NUMBER : "+cno);
		System.out.println("COLLEGE NAME : "+cname);
		System.out.println("COLLEGE ADDRESS : "+caddr);
	}
}
class DEPARTMENT extends COLLEGE
{
	int dno;
	String dname;
	void accept()
	{
		Scanner s=new Scanner(System.in);
		super.accept();
		System.out.print("ENTER THE DEPARTMENT NUMBER::");
		dno=s.nextInt();
		System.out.print("ENTER THE DEPARTMENT NAME::");
		dname=s.next();		
	}
	void display()
	{
		super.display();
		System.out.println("DEPARTMENT NUMBER : "+dno);
		System.out.println("DEPARTMENT NAME : "+dname);
	}
	
}

class slip12q1{
    public static void main(String arg[])
	{
		DEPARTMENT d=new DEPARTMENT();
		d.accept();
		d.display();
	}
}
