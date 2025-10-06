/* 
Write a program using marker interface to create a class Product 
(product_id, product_name, product_cost, product_quantity). 
Default and parameterized constructor. 
Create objects of class Product and display the contents of each object 
and also display the object count.
*/

import java.util.*;

// Marker interface (empty)
interface MarkerInterface {
}

// Product class implementing marker interface
class Product implements MarkerInterface {
    int id, cost, quantity;
    String name;

    // Default constructor
    Product() {
        id = 0;
        name = "";
        cost = 0;
        quantity = 0;
    }

    // Parameterized constructor
    Product(int id, String name, int cost, int quantity) {
        this.id = id;
        this.name = name;
        this.cost = cost;
        this.quantity = quantity;
    }

    // Display method
    void display() {
        System.out.println(id + "\t" + name + "\t" + cost + "\t" + quantity);
    }
}

// Main class
public class slip9q2 {
    public static void main(String args[]) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter number of products: ");
        int n = s.nextInt();

        Product p[] = new Product[n];
        int count = 0;  // cannot declare static inside main

        for (int i = 0; i < n; i++) {
            System.out.print("Enter Product ID: ");
            int id = s.nextInt();
            System.out.print("Enter Product Name: ");
            String name = s.next();
            System.out.print("Enter Product Cost: ");
            int cost = s.nextInt();
            System.out.print("Enter Product Quantity: ");
            int quantity = s.nextInt();

            p[i] = new Product(id, name, cost, quantity);
            count++;
        }

        System.out.println("\nProduct Details:");
        System.out.println("ID\tName\tCost\tQuantity");

        for (int i = 0; i < n; i++) {
            p[i].display();
        }

        System.out.println("\nTotal Products: " + count);
    }
}
