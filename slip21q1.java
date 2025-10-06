/* Define a class MyDate(Day, Month, year) with methods to accept and display a MyDateobject. 
Accept date as dd,mm,yyyy. Throw user defined exception "InvalidDateException" if the date 
is invalid */

import java.util.*;

// User-defined exception class
class InvalidDateException extends Exception {
    public String toString() {
        return "INVALID DATE";
    }
}

// Class to represent a date
class MyDate {
    int dd, mm, yyyy;

    // Method to accept date input
    void accept() {
        Scanner s = new Scanner(System.in);
        System.out.print("ENTER THE DAY (DD): ");
        dd = s.nextInt();
        System.out.print("ENTER THE MONTH (MM): ");
        mm = s.nextInt();
        System.out.print("ENTER THE YEAR (YYYY): ");
        yyyy = s.nextInt();
    }

    // Method to display date or throw exception if invalid
    void display() {
        try {
            if (mm < 1 || mm > 12)  // invalid month
                throw new InvalidDateException();

            // Days in each month
            int daysInMonth;
            if (mm == 1 || mm == 3 || mm == 5 || mm == 7 || mm == 8 || mm == 10 || mm == 12)
                daysInMonth = 31;
            else if (mm == 4 || mm == 6 || mm == 9 || mm == 11)
                daysInMonth = 30;
            else {
                // February check (leap year or not)
                if ((yyyy % 400 == 0) || (yyyy % 4 == 0 && yyyy % 100 != 0))
                    daysInMonth = 29;
                else
                    daysInMonth = 28;
            }

            // Check for valid day
            if (dd < 1 || dd > daysInMonth)
                throw new InvalidDateException();

            // If everything is valid, display date
            System.out.println("VALID DATE: " + dd + "/" + mm + "/" + yyyy);
        } 
        catch (InvalidDateException e) {
            System.out.println("ERROR: " + e);
        }
    }
}

// Main class
class slip21q1 {
    public static void main(String arg[]) {
        MyDate m = new MyDate();
        m.accept();
        m.display();
    }
}
