/* 
Write a program to create an abstract class “Order” having members id, description. 
Create two subclasses “PurchaseOrder” and “SalesOrder” having members customer name 
and vendor name respectively. Define methods accept() and display() in all cases. 
Create 3 objects each of PurchaseOrder and SalesOrder and accept & display details.
*/

import java.util.*;

abstract class Order {
    int id;
    String description;

    abstract void accept();
    abstract void display();
}

class PurchaseOrder extends Order {
    String customerName, vendorName;
    Scanner sc = new Scanner(System.in);

    void accept() {
        System.out.print("Enter ID: ");
        id = sc.nextInt();
        System.out.print("Enter Description: ");
        description = sc.next();
        System.out.print("Enter Customer Name: ");
        customerName = sc.next();
        System.out.print("Enter Vendor Name: ");
        vendorName = sc.next();
    }

    void display() {
        System.out.println(id + "\t" + description + "\t" + customerName + "\t" + vendorName);
    }
}

class SalesOrder extends Order {
    String customerName, vendorName;
    Scanner sc = new Scanner(System.in);

    void accept() {
        System.out.print("Enter ID: ");
        id = sc.nextInt();
        System.out.print("Enter Description: ");
        description = sc.next();
        System.out.print("Enter Customer Name: ");
        customerName = sc.next();
        System.out.print("Enter Vendor Name: ");
        vendorName = sc.next();
    }

    void display() {
        System.out.println(id + "\t" + description + "\t" + customerName + "\t" + vendorName);
    }
}

public class slip6q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter details for 3 Purchase Orders:");
        PurchaseOrder p[] = new PurchaseOrder[3];
        for (int i = 0; i < 3; i++) {
            p[i] = new PurchaseOrder();
            p[i].accept();
        }

        System.out.println("\n--- Purchase Order Details ---");
        System.out.println("ID\tDescription\tCustomer\tVendor");
        for (int i = 0; i < 3; i++) {
            p[i].display();
        }

        System.out.println("\nEnter details for 3 Sales Orders:");
        SalesOrder s[] = new SalesOrder[3];
        for (int i = 0; i < 3; i++) {
            s[i] = new SalesOrder();
            s[i].accept();
        }

        System.out.println("\n--- Sales Order Details ---");
        System.out.println("ID\tDescription\tCustomer\tVendor");
        for (int i = 0; i < 3; i++) {
            s[i].display();
        }
    }
}
