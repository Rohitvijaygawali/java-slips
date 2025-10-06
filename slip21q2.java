/*Create an employee class(id,name,deptname,salary). Define a default and parameterized 
constructor. Use ‘this’ keyword to initialize instance variables. Keep a count of objects 
created. Create objects using parameterized constructor and display the object count after 
each object is created. (Use static member and method). Also display the contents of each 
object. */

import java.util.*;
class EMPLOYEE
{
	int id;
	String name,dept;
	float sal;
	static int count=0;
	EMPLOYEE()
	{
		this.id=0;
		this.name="";
		this.dept="";
		this.sal=0;
	}
	EMPLOYEE(int id,String name,String dept,float sal)
	{
		this.id=id;
		this.name=name;
		this.dept=dept;
		this.sal=sal;
	}
	public static int getcount()
	{
		return count+=1;
	}
	void display()
	{
		System.out.println("ID = "+id);
		System.out.println("NAME = "+name);
		System.out.println("DEPARTMENT = "+dept);
		System.out.println("SALARY = "+sal);
		System.out.println("COUNT = "+getcount());
		System.out.println();
		System.out.println();
	}
	
}
class slip21q2{
    public static void main(String arg[])
	{	
		Scanner s=new Scanner(System.in);
		System.out.print("ENTER THE NUMBER OF EMPLOYEES::");
		int n=s.nextInt();
		EMPLOYEE e[]=new EMPLOYEE[n];
		for(int i=0;i<e.length;i++)
		{
			System.out.print("ENTER ID::");
			int a=s.nextInt();
			System.out.print("ENTER NAME::");
			String b=s.next();
			System.out.print("ENTER DEPARTMENT::");
			String c=s.next();
			System.out.print("ENTER SALARY::");
			float d=s.nextFloat();
			e[i]=new EMPLOYEE(a,b,c,d);
		}
		for(int i=0;i<e.length;i++)
		{
			
			e[i].display();
		}
	}
}
