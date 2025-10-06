/*Write a program to display the Employee(Empid, Empname, Empdesignation, Empsal) 
information using toString()*/



import java.util.*;
class EMPLOYEE
{
	int id;
	String name,designation;
	float sal;
	void accept()
	{
		Scanner s=new Scanner(System.in);
		System.out.print("ENTER EMPLOYEE ID::");
		id=s.nextInt();
		System.out.print("ENTER EMPLOYEE NAME::");
		name=s.next();
		System.out.print("ENTER EMPLOYEE DESIGNATION::");
		designation=s.next();
		System.out.print("ENTER EMPLOYEE SALARY::");
		sal=s.nextInt();
	}
	public String toString()
	{
		String str="ID="+id+"	NAME="+name+"	DESIGNATION="+designation+"	"+sal;
		return str;
	}
	
}

class slip6q1{
    public static void main(String arg[])
	{
		EMPLOYEE e=new EMPLOYEE();
		e.accept();
		System.out.println("EMPLOYEE DETAILS::"+e);
	}
}
