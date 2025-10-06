/*Write a package for Operation, which has two classes, Addition and Maximum. Addition has 
two methods add () and subtract (), which are used to add two integers and subtract two, 
float values respectively. Maximum has a method max () to display the maximum of two 
integers*/

import Operation.*;   // Importing the Operation package
import java.util.*;

public class slip20q2 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        Addition addObj = new Addition();
        Maximum maxObj = new Maximum();

        System.out.print("Enter two integers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.print("Enter two float values: ");
        float x = sc.nextFloat();
        float y = sc.nextFloat();

        int sum = addObj.add(a, b);
        float diff = addObj.subtract(x, y);
        int maximum = maxObj.max(a, b);

        System.out.println("\n--- Results ---");
        System.out.println("Addition of integers: " + sum);
        System.out.println("Subtraction of floats: " + diff);
        System.out.println("Maximum of integers: " + maximum);
    }
}
