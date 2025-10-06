import java.io.File;
import java.util.Scanner;

public class slip28q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the file name: ");
        String filename = sc.nextLine();

        File file = new File(filename);

        System.out.println("\n--- File Information ---");

        System.out.println("Exists: " + file.exists());
        System.out.println("Readable: " + file.canRead());
        System.out.println("Writable: " + file.canWrite());
        System.out.println("Type: " + (file.isFile() ? "Regular File" : file.isDirectory() ? "Directory" : "Unknown"));
        System.out.println("Length (bytes): " + file.length());
    }
}
