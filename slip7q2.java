import java.io.*;
import java.util.*;

 class slip7q1 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter file name: ");
        String filename = sc.nextLine();

        File file = new File(filename);
        if (!file.exists()) {
            System.out.println("File not found.");
            return;
        }

        BufferedReader br = new BufferedReader(new FileReader(file));
        StringBuilder content = new StringBuilder();
        String line;

        while ((line = br.readLine()) != null) {
            content.append(line).append("\n");
        }
        br.close();

        StringBuilder result = new StringBuilder();
        for (int i = content.length() - 1; i >= 0; i--) {
            char ch = content.charAt(i);
            if (Character.isUpperCase(ch))
                result.append(Character.toLowerCase(ch));
            else if (Character.isLowerCase(ch))
                result.append(Character.toUpperCase(ch));
            else
                result.append(ch);
        }

        System.out.println("\nModified content (Reversed + Case Changed):\n");
        System.out.println(result.toString());
        
    }
}
