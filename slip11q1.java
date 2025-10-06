/*Define an interface “Operation” which has method volume( ).Define a constant PI having a value 
3.142 Create a class cylinder which implements this interface (members – radius,height). Create 
one object and calculate the volume. */
import java.util.*;
interface OPERATION
{
	void volume();
	final double PI=3.142;
}
class CYLINDER implements OPERATION
{
	double radius,height,v;
	public void accept()
	{
		Scanner s=new Scanner(System.in);
		System.out.print("ENTER RADIUS::");
		radius=s.nextInt();
		System.out.print("ENTER HEIGHT::");
		height=s.nextInt();		
	}
	public void volume()
	{
		v=PI*(radius*radius)*height;
	}
	public void display()
	{
		System.out.println("VOLUME OF CYLINDER = "+v);
	}
	
}

class slip11q1{
    public static void main(String arg[])
	{
		CYLINDER c=new CYLINDER();
		c.accept();
		c.volume();
		c.display();
	}
}
