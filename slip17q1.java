/* 
Write a program to design a superclass Customer (name, phone-number). 
Derive a class Depositor (accno, balance) from Customer. 
Again, derive a class Borrower (loan-no, loan-amt) from Depositor. 
Write necessary member functions to read and display the details of ‘n’ customers.
*/

import java.util.*;

class Customer {
    String name;
    long phone;

    void acceptCustomer() {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Customer Name: ");
        name = s.nextLine();
        System.out.print("Enter Customer Phone Number: ");
        phone = s.nextLong();
    }

    void displayCustomer() {
        System.out.println("Name: " + name);
        System.out.println("Phone Number: " + phone);
    }
}

class Depositor extends Customer {
    int accNo;
    double balance;

    void acceptDepositor() {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Account Number: ");
        accNo = s.nextInt();
        System.out.print("Enter Balance: ");
        balance = s.nextDouble();
    }

    void displayDepositor() {
        System.out.println("Account Number: " + accNo);
        System.out.println("Balance: " + balance);
    }
}

class Borrower extends Depositor {
    int loanNo;
    double loanAmt;

    void acceptBorrower() {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Loan Number: ");
        loanNo = s.nextInt();
        System.out.print("Enter Loan Amount: ");
        loanAmt = s.nextDouble();
    }

    void displayBorrower() {
        System.out.println("Loan Number: " + loanNo);
        System.out.println("Loan Amount: " + loanAmt);
    }
}

public class slip17q1 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the number of customers: ");
        int n = s.nextInt();

        Borrower[] b = new Borrower[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Enter details for Customer " + (i + 1) + " ---");
            b[i] = new Borrower();
            b[i].acceptCustomer();
            b[i].acceptDepositor();
            b[i].acceptBorrower();
        }

        System.out.println("\n======= Customer Details =======");
        for (int i = 0; i < n; i++) {
            System.out.println("\nCustomer " + (i + 1) + ":");
            b[i].displayCustomer();
            b[i].displayDepositor();
            b[i].displayBorrower();
        }
    }
}
