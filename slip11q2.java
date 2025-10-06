/* Write a program to accept the username and password from user if username and password are 
not same then raise "Invalid Password" with appropriate msg.  */

import java.util.*;
class UserException extends Exception
{
	public String toString()
	{
		String str="INVALID LOGIN";
		return str;
	}
}
class USERPASS
{
	String username,password;
	Scanner s=new Scanner(System.in);
	void accept()
	{
		System.out.print("USERNAME::");
		username=s.next();
		System.out.print("PASSWORD::");
		password=s.next();	
	}
	void display()
	{
		try
		{
			if(username.equals(password))
			{
				System.out.println("LOGGED IN SUCCESSFULLY");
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

class slip11q2{
    public static void main(String arg[])
	{
		USERPASS up=new USERPASS();
		up.accept();
		up.display();
	}

}
