/*Write a Program to illustrate multilevel Inheritance such that country is inherited from 
continent. State is inherited from country. Display the place, state, country and continent.*/

/*Write a program for multilevel inheritance such that Country is inherited from Continent. 
State is inherited from Country. Display the place, State, Country and Continent.*/

import java.util.*;

class Continent {
    String continent;
}

class Country extends Continent {
    String country;
}

class State extends Country {
    String state, place;
}

public class slip20q1 extends State {
    void accept() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Continent name: ");
        continent = sc.nextLine();
        System.out.println("Enter Country name: ");
        country = sc.nextLine();
        System.out.println("Enter State name: ");
        state = sc.nextLine();
        System.out.println("Enter Place name: ");
        place = sc.nextLine();
    }

    void display() {
        System.out.println("\n--- Location Details ---");
        System.out.println("Continent : " + continent);
        System.out.println("Country   : " + country);
        System.out.println("State     : " + state);
        System.out.println("Place     : " + place);
    }

    public static void main(String args[]) {
        slip20q1 obj = new slip20q1();
        obj.accept();
        obj.display();
    }
}
