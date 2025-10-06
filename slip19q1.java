/*Write a program to accept the two dimensional array from user and display sum of its diagonal 
elements.*/

/* Write a program to accept a two dimensional array from user 
   and display sum of its diagonal elements. */

import java.util.*;

class slip19q1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int r, c;

        System.out.print("Enter number of rows: ");
        r = sc.nextInt();
        System.out.print("Enter number of columns: ");
        c = sc.nextInt();

        int a[][] = new int[r][c];

        System.out.println("Enter elements of matrix:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        int sum = 0;
        // Sum of main diagonal elements (where row == column)
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (i == j) {
                    sum += a[i][j];
                }
            }
        }

        System.out.println("\nMatrix:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                System.out.print(a[i][j] + "\t");
            }
            System.out.println();
        }

        System.out.println("\nSum of diagonal elements = " + sum);
    }
}
