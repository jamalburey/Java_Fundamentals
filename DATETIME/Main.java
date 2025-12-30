package java_essentials.DATETIME;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args) {

        // Java Date & Time Examples:
        // LocalDate = represents a date (yyyy-MM-dd)
        // LocalTime = represents a time (HH:mm:ss)
        // LocalDateTime = represents both date & time
        // Instant = represents a UTC timestamp

        System.out.println("=== Current Date & Time Examples ===\n");

        LocalDate date = LocalDate.now();
        System.out.println("Current LocalDate: " + date + "\n");

        LocalTime time = LocalTime.now();
        System.out.println("Current LocalTime: " + time + "\n");

        LocalDateTime dateTime = LocalDateTime.now();
        System.out.println("Current LocalDateTime: " + dateTime + "\n");

        Instant instant = Instant.now(); // UTC timestamp
        System.out.println("Current Instant (UTC): " + instant + "\n");

        // Custom format for LocalDateTime
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM-dd-yyyy HH:mm:ss");
        String formattedDateTime = dateTime.format(formatter);
        System.out.println("Formatted LocalDateTime: " + formattedDateTime + "\n");

        // Example of creating a specific date
        LocalDate christmas = LocalDate.of(2024, 12, 25);
        System.out.println("Custom LocalDate: " + christmas);
    }
}
