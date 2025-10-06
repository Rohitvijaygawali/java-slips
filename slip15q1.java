import java.io.*;
import java.util.*;

public class slip15q1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the first file name (source): ");
        String f1name = sc.next();

        System.out.print("Enter the second file name (destination): ");
        String f2name = sc.next();

        File f1 = new File(f1name);

        if (!f1.exists()) {
            System.out.println("Source file does not exist.");
            return;
        }

        try (
            BufferedReader reader = new BufferedReader(new FileReader(f1));
            BufferedWriter writer = new BufferedWriter(new FileWriter(f2name))
        ) {
            String line;
            while ((line = reader.readLine()) != null) {
                writer.write(line);
                writer.newLine();
            }
            System.out.println("File copied successfully.");
        } catch (IOException e) {
            System.out.println("Error during file copy: " + e.getMessage());
        }
    }
}
