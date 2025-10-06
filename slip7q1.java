import java.util.*;
class BANK
{
	int acno,bal,d,w;
	void accept()
	{
		Scanner s=new Scanner(System.in);
		System.out.print("ENTER THE ACCOUNT NUMBER::");
		acno=s.nextInt();
		System.out.print("ENTER THE BALANCE::");
		bal=s.nextInt();		
	}
	void deposit()
	{
		Scanner s=new Scanner(System.in);
		System.out.print("ENTER THE AMOUNT TO BE DEPOSITED::");
		d=s.nextInt();
		bal+=d;
		System.out.println("DEPOSITED SUCCESSFULLY");
	}
	void withdraw()
	{
		Scanner s=new Scanner(System.in);
		System.out.print("ENTER THE AMOUNT TO BE WITHDRAWN::");
		w=s.nextInt();
		if(bal<1000)
		{
			System.out.println("LOW BALANCE,CANNOT WITHDRAW");
		}
		else if(w>bal)
		{
			System.out.println("INSUFFICIENT BALANCE");
		}
		else
		{
			bal-=w;
			System.out.println("WITHDRAWN SUCCESSFULLY");
		}
	}
	void display()
	{
		System.out.println("OUTSTANDING BALANCE = "+bal);
	}
	
}

class slip7q1{
    public static void main(String arg[])
	{
		Scanner s=new Scanner(System.in);
		BANK b=new BANK();
		b.accept();
		while(true)
		{
			System.out.println("MENU::");
			System.out.println("1.DEPOSIT");
			System.out.println("2.WITHDRAW");
			System.out.println("3.CHECK BALANCE");
			System.out.println("4.EXIT");
			System.out.print("ENTER YOUR CHOICE::");
			int choice=s.nextInt();
			switch(choice)
			{
				case 1:
					b.deposit();
					break;
				case 2:
					b.withdraw();
					break;
				case 3:
					b.display();
					break;
				case 4:
					System.exit(0);
				default:
					System.out.println("INVALID ARGUMNENT");
			}
		}
	}
}
