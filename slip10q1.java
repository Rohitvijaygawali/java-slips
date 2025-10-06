/* Write a program to find the cube of a given number using functional interface. */

import java.util.*;

// Functional Interface
interface CubeCalculator {
    int calculate(int n);
}

class Cube {
    Cube() {
        // Lambda expression to calculate cube
        CubeCalculator cubecalc = n -> n * n * n;

        Scanner s = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = s.nextInt();

        int cube = cubecalc.calculate(n);
        System.out.println("Cube of " + n + " is " + cube);
    }
}

public class slip10q1 {
    public static void main(String args[]) {
        new Cube();
    }
}
