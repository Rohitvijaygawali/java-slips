/* Define a class ‘Donor’ to store the below mentioned details of a blood donor. name, age, 
address, contactnumber, bloodgroup, date of last donation. Create ‘n’ objects of this class for 
all the regular donors at Pune. Write these objects to a file. Read these objects from the file and 
display only those donors’ details whose blood group is ‘A+ve’ and had not donated for the 
recent six months. */

import java.io.*;
import java.util.*;
import java.time.*;
import java.time.format.DateTimeFormatter;

class Donor implements Serializable {
    String name;
    int age;
    String address;
    String contactNumber;
    String bloodGroup;
    String lastDonationDate; // format: yyyy-MM-dd

    Donor(String name, int age, String address, String contactNumber, String bloodGroup, String lastDonationDate) {
        this.name = name;
        this.age = age;
        this.address = address;
        this.contactNumber = contactNumber;
        this.bloodGroup = bloodGroup;
        this.lastDonationDate = lastDonationDate;
    }

    void display() {
        System.out.println("Name: " + name + ", Age: " + age + ", Address: " + address + 
                           ", Contact: " + contactNumber + ", Blood Group: " + bloodGroup + 
                           ", Last Donation: " + lastDonationDate);
    }
}

public class slip26q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Donor> donors = new ArrayList<>();
        DateTimeFormatter df = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        System.out.print("Enter number of donors: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        // Accept donor details
        for (int i = 0; i < n; i++) {
            System.out.println("Enter details for donor " + (i + 1) + ":");
            System.out.print("Name: "); String name = sc.nextLine();
            System.out.print("Age: "); int age = sc.nextInt(); sc.nextLine();
            System.out.print("Address: "); String address = sc.nextLine();
            System.out.print("Contact Number: "); String contact = sc.nextLine();
            System.out.print("Blood Group: "); String bloodGroup = sc.nextLine();
            System.out.print("Last Donation Date (yyyy-MM-dd): "); String lastDate = sc.nextLine();

            donors.add(new Donor(name, age, address, contact, bloodGroup, lastDate));
        }

        // Write donors to file
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("donors.dat"))) {
            oos.writeObject(donors);
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e);
        }

        // Read donors from file
        List<Donor> readDonors = null;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("donors.dat"))) {
            readDonors = (List<Donor>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error reading from file: " + e);
        }

        // Display eligible donors
        if (readDonors != null) {
            System.out.println("\nEligible donors (A+ve and not donated in last 6 months):");
            LocalDate sixMonthsAgo = LocalDate.now().minusMonths(6);
            for (Donor d : readDonors) {
                LocalDate lastDonation = LocalDate.parse(d.lastDonationDate, df);
                if (d.bloodGroup.equalsIgnoreCase("A+ve") && lastDonation.isBefore(sixMonthsAgo)) {
                    d.display();
                }
            }
        }
    }
}
