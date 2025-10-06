/*Write a program to  define a class Account having members custname, accno. Define default 
and parameterized constructor. Create a subclass called SavingAccount with member savingbal, 
minbal. Create a derived class AccountDetail that extends the class SavingAccount with 
members, depositamt and withdrawalamt. Write a appropriate method to display customer 
details.*/


class ACCOUNT
{
	String cname;
	int acno;
	ACCOUNT()
	{
		cname="";
		acno=0;
	}
	ACCOUNT(String cname,int acno)
	{
		this.cname=cname;
		this.acno=acno;
	}
	void display()
	{
		System.out.println("CUSTOMER NAME : "+cname);
		System.out.println("ACCOUNT NUMBER : "+acno);
	}
}
class SAVINGSACCOUNT extends ACCOUNT
{
	int savings_balance,min_balance;
	SAVINGSACCOUNT()
	{	
		savings_balance=0;
		min_balance=0;
	}
	SAVINGSACCOUNT(String a,int b,int c,int d)
	{	
		super(a,b);
		this.savings_balance=c;
		this.min_balance=d;
	}
	void display()
	{
		super.display();
		System.out.println("SAVINGS BALANCE : "+savings_balance);
		System.out.println("MINIMUM BALANCE : "+min_balance);
	}
}
class ACCOUNTDETAIL extends SAVINGSACCOUNT
{
	int deposit_amount,withdraw_amount;
	ACCOUNTDETAIL()
	{
		deposit_amount=0;
		withdraw_amount=0;
	}
	ACCOUNTDETAIL(String a,int b,int c,int d,int e,int f)
	{
		super(a,b,c,d);
		this.deposit_amount=e;
		this.withdraw_amount=f;
	}
	void display()
	{
		super.display();
		System.out.println("DEPOSIT AMOUNT : "+deposit_amount);
		System.out.println("WITHDRAW AMOUNT : "+withdraw_amount);
	}
	
	
}
 class slip15q2{
    public static void main(String arg[])
	{
		ACCOUNTDETAIL ad=new ACCOUNTDETAIL("SAHIL",410,10000,2000,100000,50000);
		ad.display();
	}
 }