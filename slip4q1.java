/* Write a program to print an array after changing the rows and columns of a given 
two-dimensional array.*/

import java.util.*;

 class Matrix {
    int r, c;
    int a[][];

    void accept() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        r = sc.nextInt();
        System.out.print("Enter number of columns: ");
        c = sc.nextInt();

        a = new int[r][c]; // initialize array
        System.out.println("Enter the matrix:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                a[i][j] = sc.nextInt();
            }
        }
    }

    void interchange() {
        int b[][] = new int[c][r]; // transpose: size c x r
        System.out.println("\nMatrix after changing rows and columns:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                b[j][i] = a[i][j];
            }
        }

        // Display transposed matrix
        for (int i = 0; i < c; i++) {
            for (int j = 0; j < r; j++) {
                System.out.print(b[i][j] + " ");
            }
            System.out.println();
        }
    }

    
}
public class slip4q1{
    public static void main(String args[]) {
        Matrix m = new Matrix();
        m.accept();
        m.interchange();
    }
}