/*Write a program to create an abstract class named Shape that contains two integers and an 
empty method named printArea(). Provide three classes named Rectangle, Triangle and Circle 
such that each one of the classes extends the class Shape. Each one of the classes contain only 
the method printArea() that prints the area of the given shape.  (use method overriding). */

abstract class SHAPE
{
	int a,b;
	void printArea()
	{
	
	}
}
class RECTANGLE extends SHAPE
{
	int l,b;
	void printArea(int l,int b)
	{
		int area=l*b;
		System.out.println("AREA OF RECTANGLE = "+area);
	}
}
class TRIANGLE extends SHAPE
{
	int h,b;
	void printArea(int h,int b)
	{
		float area=(float)(h*b)/2;
		System.out.println("AREA OF RECTANGLE = "+area);
	}
}
class CIRCLE extends SHAPE
{
	int r;
	void printArea(int r)
	{
		float area=(float)3.14*(r*r);
		System.out.println("AREA OF RECTANGLE = "+area);
	}
}
class slip22q1
{
	public static void main(String arg[])
	{
		RECTANGLE r=new RECTANGLE();
		TRIANGLE t=new TRIANGLE();
		CIRCLE c=new CIRCLE();
		r.printArea(3,4);
		t.printArea(5,6);
		c.printArea(7);
	}
}
