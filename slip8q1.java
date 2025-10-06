/* Create a class Sphere, to calculate the volume and surface area of sphere. 
(Hint : Surface area=4*3.14(r*r), Volume=(4/3)3.14(r*r*r))*/

import java.util.*;
class SPHERE
{
	SPHERE()
	{
		Scanner s=new Scanner(System.in);
		float v,sa,r;
		System.out.print("ENTER THE RADIUS::");
		r=s.nextInt();
		v=(float)((4/3)*3.14*(r*r*r));
		sa=(float)(4*3.14*(r*r));
		System.out.println("SURFACE AREA = "+sa);
		System.out.println("VOLUME = "+v);
	}
}

class slip8q1{
    public static void main(String args[]){
        new SPHERE();
    }
}
