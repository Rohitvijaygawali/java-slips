/*Create a class Student(rollno, name ,class, per), to read student information from the console 
and display them (Using  BufferedReader class)*/
import java.io.*;

class Student {
    int rollno;
    String name;
    String sclass;
    float per;

    void accept() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter Roll No: ");
        rollno = Integer.parseInt(br.readLine());

        System.out.print("Enter Name: ");
        name = br.readLine();

        System.out.print("Enter Class: ");
        sclass = br.readLine();

        System.out.print("Enter Percentage: ");
        per = Float.parseFloat(br.readLine());
    }

    void display() {
        System.out.println("\nStudent Details:");
        System.out.println("Roll No: " + rollno);
        System.out.println("Name: " + name);
        System.out.println("Class: " + sclass);
        System.out.println("Percentage: " + per);
    }

   
}
class slip25q1{
     public static void main(String[] args) {
        Student s = new Student();
        try {
            s.accept();
            s.display();
        } catch (IOException e) {
            System.out.println("Error reading input: " + e);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format: " + e);
        }
    }
}
