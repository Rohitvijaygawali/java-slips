import java.io.*;

public class slip13q1 {
    public static void main(String args[]) {
        if (args.length < 1) {
            System.out.println("Please provide a filename as a command-line argument.");
            return;
        }

        String filename = args[0];
        File file = new File(filename);

        if (!file.exists()) {
            System.out.println("File does not exist.");
            return;
        }

        int lineCount = 0;
        int wordCount = 0;

        try {
            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;

            while ((line = br.readLine()) != null) {
                lineCount++;
                String[] words = line.split(" ");
                wordCount += words.length;
            }

            br.close();
            System.out.println("Lines: " + lineCount);
            System.out.println("Words: " + wordCount);
        } catch (IOException e) {
            System.out.println("Error reading the file: " + e.getMessage());
        }
    }
}
