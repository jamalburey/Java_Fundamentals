package java_essentials.AudioPlayer;

import java.util.Scanner;
import java.io.File;
import java.io.IOException;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

/**
 * A simple audio player in Java using the javax.sound.sampled package.
 * Supports .wav, .au, and .aiff audio files.
 */
public class AudioPlayerDemo {

    public static void main(String[] args) {

        // Path to audio file (prefer relative path for GitHub)
        String filePath = "/home/jb/PROJECTS/PERONSAL_PROJECTS/VS CODE /Java Course /java_essentials/AudioPlayer/10 Chris Brown - Loveeeeeee No One Else (feat. Rihanna & Future)(1).wav"; // Place your file in the same folder as this class
        File audioFile = new File(filePath);

        try (Scanner sc = new Scanner(System.in);
             AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile)) {

            // Create Clip object
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);

            String response = "";

            while (!response.equals("Q")) {
                System.out.println("\nAudio Player Menu:");
                System.out.println("P = Play");
                System.out.println("S = Stop");
                System.out.println("R = Reset");
                System.out.println("Q = Quit");
                System.out.print("Enter your choice: ");

                response = sc.next().toUpperCase();

                switch (response) {
                    case "P" -> clip.start();                   // Start playing
                    case "S" -> clip.stop();                    // Stop playing
                    case "R" -> clip.setMicrosecondPosition(0); // Reset to beginning
                    case "Q" -> clip.close();                   // Close clip and exit
                    default -> System.out.println("Invalid choice, try again.");
                }
            }

        } catch (UnsupportedAudioFileException e) {
            System.out.println("Error: Unsupported audio file format.");
        } catch (LineUnavailableException e) {
            System.out.println("Error: Audio line unavailable.");
        } catch (IOException e) {
            System.out.println("Error: Could not read audio file.");
        } finally {
            System.out.println("Thanks for listening!");
        }
    }
}
