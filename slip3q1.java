/* Write a program to accept ‘n’ name of cities from the user and sort them in ascending order. */

import java.util.*;

class slip3q1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of cities: ");
        int n = sc.nextInt();
        String cities[] = new String[n];
        System.out.println("Enter city names:");
        for (int i = 0; i < n; i++) {
            cities[i] = sc.nextLine();
        }
        Arrays.sort(cities);
        System.out.println("\nCities in ascending order:");
        for (int i = 0; i < n; i++) {
            System.out.println(cities[i]);
        }
    }
}
