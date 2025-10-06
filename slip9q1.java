/*Define a “Clock” class that does the following ; 
a. Accept Hours, Minutes and Seconds 
b. Check the validity of numbers 
c. Set the time to AM/PM mode 
Use the necessary constructors and methods to do the above task*/

import java.util.*;
class UserException extends Exception
{
	public String toString()
	{
		String str="INVALID TIME FORMAT";
		return str;
	}
}
class CLOCK
{
	int h,m,s;
	String mode;
	CLOCK(int h,int m,int s,String mode)
	{
		this.h=h;
		this.m=m;
		this.s=s;
		this.mode=mode;
	}
	void display()
	{
		try
		{
			if(h<=12 && h>0 && m<=59 && m>=0 && s<=59 && s>=0)
			{
				System.out.println(h+":"+m+":"+s+" "+mode);	
			}
			else
			{
				throw new UserException();
			}
		}catch(UserException e)
		{
			System.out.println("ERROR : "+e);
		}
	}
	
}
class slip9q1{
    public static void main(String arg[])
	{
		Scanner s=new Scanner(System.in);
		System.out.print("ENTER THE HOURS::");
		int h=s.nextInt();
		System.out.print("ENTER THE MINUTES::");
		int m=s.nextInt();
		System.out.print("ENTER THE SECONDS::");
		int ss=s.nextInt();
		System.out.print("ENTER THE MODE(AM/PM)::");
		String mode=s.next();				
		CLOCK c=new CLOCK(h,m,ss,mode);
		c.display();
	}
}

		
