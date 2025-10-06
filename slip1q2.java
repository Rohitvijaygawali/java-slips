/* Define an abstract class Staff with protected members id and name.
   Define a parameterized constructor.
   Define one subclass OfficeStaff with member department.
   Create n objects of OfficeStaff and display all details.
*/

import java.util.*;

abstract class Staff {
    protected int id;
    protected String name;

    Staff(int id, String name) {
        this.id = id;
        this.name = name;
    }

    abstract void display(); // no body
}

class OfficeStaff extends Staff {
    String dp;

    OfficeStaff(int id, String name, String dp) {
        super(id, name);
        this.dp = dp;
    }

    void display() {
        System.out.println("ID: " + id + " | Name: " + name + " | Department: " + dp);
    }
}

public class slip1q2 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of staff: ");
        int n = sc.nextInt();

        OfficeStaff arr[] = new OfficeStaff[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter id, name, and department for staff " + (i + 1) + ":");
            int id = sc.nextInt();
            String name = sc.next();
            String dp = sc.next();
            arr[i] = new OfficeStaff(id, name, dp);
        }

        System.out.println("\n--- Staff Details ---");
        for (int i = 0; i < n; i++) {
            arr[i].display();
        }
    }
}
