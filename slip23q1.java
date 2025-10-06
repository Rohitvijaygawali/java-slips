/*Define  a  class  MyNumber  having  one  private  int data  member.  Write  a  default  constructor  to 
initialize  it  to  0  and  another  constructor  to  initialize  it  to  a  value  (Use  this).  Write  methods 
isNegative,  isPositive,  isZero,  isOdd,  isEven.  Create  an  object  in  main.Use  command  line 
arguments to pass a value to the Object.*/

import java.util.*;
class MYNUMBER
{
	private int n;
	MYNUMBER()
	{
		n=0;
	}
	MYNUMBER(int n)
	{
		this.n=n;
	}
	void isNegative()
	{
		if(n<0)
		{
			System.out.println(n+" IS NEGATIVE");
		}
		else
		{
			System.out.println(n+" IS NOT NEGATIVE");
		}
	}
	void isPositive()
	{
		if(n>0)
		{
			System.out.println(n+" IS POSITIVE");
		}
		else
		{
			System.out.println(n+" IS NOT POSITIVE");
		}
	}	
	void isZero()
	{
		if(n==0)
		{
			System.out.println(n+" IS ZERO");
		}
		else
		{
			System.out.println(n+" IS NOT ZERO");
		}
	}
	void isEven()
	{
		if((n%2)==0)
		{
			System.out.println(n+" IS EVEN");
		}
		else
		{
			System.out.println(n+" IS NOT EVEN");
		}
	}	
	void isOdd()
	{
		if((n%2)!=0)
		{
			System.out.println(n+" IS ODD");
		}
		else
		{
			System.out.println(n+" IS NOT ODD");
		}
	}		
	
}
class slip23q1{
    public static void main(String arg[])
	{
		if(arg.length!=1)
		{
			System.out.println("INVALID INPUT");
			System.exit(0);
		}
		int n=Integer.parseInt(arg[0]);
		MYNUMBER m=new MYNUMBER(n);
		m.isPositive();
		m.isNegative();
		m.isZero();
		m.isEven();
		m.isOdd();
	}
}
