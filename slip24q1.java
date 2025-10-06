/* Create an abstract class 'Bank' with an abstract method 'getBalance'. Rs.100, Rs.150 and 
Rs.200 are deposited in banks A, B and C respectively. 'BankA', 'BankB' and 'BankC' 
are subclasses of class 'Bank', each having a method named 'getBalance'. Call this method 
by creating an object of each of the three classes.*/
abstract class BANK
{
	void getbalance()
	{
	
	}
}
class BANK_A extends BANK
{
	int bal=0;
	void getbalance()
	{
		bal+=100;
		System.out.println("BANK A BALANCE : "+bal);
	}
}
class BANK_B extends BANK
{
	int bal=0;
	void getbalance()
	{
		bal+=150;
		System.out.println("BANK B BALANCE : "+bal);
	}
}
class BANK_C extends BANK
{
	int bal=0;
	void getbalance()
	{
		bal+=200;
		System.out.println("BANK C BALANCE : "+bal);
	}
}
class slip24q1
{
	public static void main(String arg[])
	{
		BANK_A a=new BANK_A();
		a.getbalance();
		BANK_B b=new BANK_B();
		b.getbalance();
		BANK_C c=new BANK_C();
		c.getbalance();
	}
}

