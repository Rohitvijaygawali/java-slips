/**Define a Item class (item_number, item_name, item_price). Define a default and parameterized 
constructor. Keep a count of objects created. Create objects using parameterized constructor 
and display the object count after each object is created.(Use static member and method). Also 
display the contents of each object. */

import java.util.*;
class ITEM
{
	int ino;
	String iname;
	float iprice;
	static int count=0;
	ITEM()
	{
		ino=0;
		iname="";
		iprice=0;
	}
	ITEM(int a,String b,float c)
	{
		this.ino=a;
		this.iname=b;
		this.iprice=c;
	}
	public static int icount()
	{
		return count+=1;
	}
	void display()
	{
		System.out.println("ITEM NUMBER = "+ino);
		System.out.println("ITEM NAME = "+iname);
		System.out.println("ITEM PRICE = "+iprice);
		System.out.println("COUNT = "+icount());
	}
	
}
class slip26q1{
    public static void main(String arg[])
	{
		Scanner s=new Scanner(System.in);
		System.out.print("ENTER THE NUMBER OF ITEMS::");
		int n=s.nextInt();
		ITEM it[]=new ITEM[n];
		for(int i=0;i<n;i++)
		{
			System.out.print("ENTER ITEM NUMBER::");
			int a=s.nextInt();
			System.out.print("ENTER ITEM NAME::");
			String b=s.next();
			System.out.print("ENTER ITEM PRICE::");
			float c=s.nextFloat();	
			it[i]=new ITEM(a,b,c);
		}
		for(int i=0;i<n;i++)
		{
			it[i].display();
		}
	}
}
