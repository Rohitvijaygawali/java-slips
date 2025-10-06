import java.util.*;

class slip5q2 {
    int a[][], b[][], r, c;
    Scanner s = new Scanner(System.in);

    void accept() {
        System.out.print("Enter number of rows and columns: ");
        r = s.nextInt();
        c = s.nextInt();

        a = new int[r][c];
        b = new int[r][c];

        System.out.println("Enter first matrix elements:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                a[i][j] = s.nextInt();
            }
        }

        System.out.println("Enter second matrix elements:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                b[i][j] = s.nextInt();
            }
        }
    }

    void display(int m[][]) {
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                System.out.print(m[i][j] + " ");
            }
            System.out.println();
        }
    }

    void add() {
        int sum[][] = new int[r][c];
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                sum[i][j] = a[i][j] + b[i][j];
            }
        }
        System.out.println("Addition of matrices:");
        display(sum);
    }

    void multiply() {
        int mul[][] = new int[r][c];
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                mul[i][j] = 0;
                for (int k = 0; k < c; k++) {
                    mul[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        System.out.println("Multiplication of matrices:");
        display(mul);
    }

    void menu() {
        int ch;
        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Addition");
            System.out.println("2. Multiplication");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            ch = s.nextInt();

            switch (ch) {
                case 1:
                    add();
                    break;
                case 2:
                    multiply();
                    break;
                case 3:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (ch != 3);
    }

    public static void main(String args[]) {
        slip5q2 obj = new slip5q2();
        obj.accept();
        obj.menu();
    }
}
