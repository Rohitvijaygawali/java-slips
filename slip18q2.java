/* Define a class CricketPlayer (name,no_of_innings,no_of_times_notout, totalruns, bat_avg).
Create an array of n player objects. Calculate the batting average for each player using static 
method avg(). Define a static sort method which sorts the array on the basis of average. 
Display the player details in sorted order. */

import java.util.*;

class CricketPlayer {
    String name;
    int no_of_innings;
    int no_of_times_notout;
    int total_runs;
    float bat_avg;

    // Constructor
    CricketPlayer(String name, int no_of_innings, int no_of_times_notout, int total_runs) {
        this.name = name;
        this.no_of_innings = no_of_innings;
        this.no_of_times_notout = no_of_times_notout;
        this.total_runs = total_runs;
        this.bat_avg = avg(this);
    }

    // Static method to calculate average
    static float avg(CricketPlayer p) {
        int outs = p.no_of_innings - p.no_of_times_notout;
        if (outs == 0)
            return p.total_runs; // Avoid division by zero
        else
            return (float) p.total_runs / outs;
    }

    // Static method to sort by average (descending order)
    static void sort(CricketPlayer arr[]) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i].bat_avg < arr[j].bat_avg) {
                    CricketPlayer temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
    }

    // Display player info
    void display() {
        System.out.printf("%-10s  %-5d  %-5d  %-8d  %-6.2f\n",
                name, no_of_innings, no_of_times_notout, total_runs, bat_avg);
    }
}

public class slip18q2 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of players: ");
        int n = sc.nextInt();

        CricketPlayer[] arr = new CricketPlayer[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for player " + (i + 1) + ":");
            System.out.print("Name: ");
            String name = sc.next();
            System.out.print("No. of innings: ");
            int in = sc.nextInt();
            System.out.print("No. of times not out: ");
            int notout = sc.nextInt();
            System.out.print("Total runs: ");
            int runs = sc.nextInt();

            arr[i] = new CricketPlayer(name, in, notout, runs);
        }

        CricketPlayer.sort(arr);

        System.out.println("\nPlayer Details (Sorted by Batting Average):");
        System.out.println("Name        Inn   NO    Runs     Avg");
        System.out.println("----------------------------------------");

        for (CricketPlayer p : arr)
            p.display();
    }
}
