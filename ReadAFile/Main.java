package java_essentials.ReadAFile;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {

        /* Reading a file in Java: 3 popular options
           1. BufferedReader + FileReader: Best for reading text files line-by-line
           2. FileInputStream: Best for binary files (images, audio, etc.)
           3. RandomAccessFile: Read/write specific portions of large files */

        // Example: BufferedReader + FileReader
        String path = "/home/jb/Desktop/test.txt";

        try {
            // Auto-close BufferedReader
            try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
                System.out.println("Confirmation: File has been read!");

                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println(line);
                }
            }
            System.out.println("SUCCESS!");

        } catch (FileNotFoundException e) {
            System.out.println("Could not locate file: " + path);
        } catch (IOException e) {
            System.out.println("Something went wrong while reading the file.");
        }
    }
}
