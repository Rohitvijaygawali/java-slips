/* Define a class patient (patient_name, patient_age, patient_oxy_level, patient_HRCT_report).
Create an object of patient. Handle appropriate exception while patient oxygen level less than
95% and HRCT scan report greater than 10, then throw user defined Exception 
“Patient is Covid Positive(+) and Need to Hospitalized” otherwise display its information. */

import java.util.*;

class PatientException extends Exception {
    public String toString() {
        return "PATIENT IS COVID POSITIVE(+) AND NEED TO BE HOSPITALIZED";
    }
}

class Patient {
    String name;
    int age, oxygen, HRCT;

    Patient() {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Enter patient name:");
            name = sc.nextLine();

            System.out.println("Enter age:");
            age = sc.nextInt();

            System.out.println("Enter oxygen level:");
            oxygen = sc.nextInt();

            System.out.println("Enter HRCT report:");
            HRCT = sc.nextInt();

            if (oxygen < 95 && HRCT > 10) {
                throw new PatientException();
            } else {
                System.out.println("\nNAME\tAGE\tOXYGEN\tHRCT");
                System.out.println(name + "\t" + age + "\t" + oxygen + "\t" + HRCT);
            }
        } 
        catch (PatientException e) {
            System.out.println("\nERROR: " + e);
        }
    }
}

public class slip3q2 {
    public static void main(String args[]) {
        new Patient();
    }
}
