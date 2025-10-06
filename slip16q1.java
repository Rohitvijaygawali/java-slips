/*
 Write a program to find the Square of given number using function interface. 
 */

import java.util.*;
interface SQUARE
{
	int calculate(int n);
}
class NUMBER
{
	NUMBER()
	{
		SQUARE c=n->n*n;
		Scanner s=new Scanner(System.in);
		System.out.print("ENTER A NUMBER ::");
		int n=s.nextInt();
		
		int square=c.calculate(n);
		System.out.println("SQUARE OF "+n+" IS "+square);
	}
}
class slip16q1{
    public static void main(String arg[]){
        new NUMBER();
    }
}
