package java_essentials.WriteAFile;

import java.io.FileWriter;
import java.io.IOException;
import java.io.FileNotFoundException;

public class Main {
    @SuppressWarnings("unused")
    public static void main(String[] args) {

        /* 
         * How to write a file using Java (4 popular options):
         * 
         * FileWriter      = Good for small or medium-sized text files.
         * BufferedWriter  = Better performance for large amounts of text.
         * PrintWriter     = Best for structured data, like reports or logs.
         * FileOutputStream= Best for binary files (e.g., images, audio files).
         */

        // Best practice: Be specific with exceptions

        String filePath = "home\\jb\\test.txt"; // Use double backslashes for Windows paths
        String textContent = "I like Pizza!\nIt's really good!";

        // Example of multiline string (Java 15+)
        String song = """
                Roses are Red
                Violets are Blue 
                BOOTY, BOOTY, BOOTY
                Rockin' everywhere!
                """;

        try (FileWriter writer = new FileWriter(filePath)) {
            // Write content to file
            writer.write(song);
            System.out.println("File written successfully!");
        } catch (FileNotFoundException e) {
            System.out.println("Could not locate file location");
        } catch (IOException ee) {
            System.out.println("Something went wrong :(");
        } finally {
            System.out.println("This always prints");
        }

    }
}
