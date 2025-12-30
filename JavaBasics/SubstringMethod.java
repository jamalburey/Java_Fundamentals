package java_essentials.JavaBasics;

import java.util.Scanner;

public class SubstringMethod {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Get email from the user
        System.out.print("Please enter your email: ");
        String emailInput = sc.nextLine().trim();

        // Basic validation: Check if input contains "@"
        if (!emailInput.contains("@")) {
            System.out.println("Invalid email! Please include '@' in your email.");
        } else {
            // Extract username (before '@') and domain (after '@')
            String username = emailInput.substring(0, emailInput.indexOf("@"));
            String domain = emailInput.substring(emailInput.indexOf("@") + 1);

            System.out.println("Username: " + username);
            System.out.println("Domain: " + domain);
        }

        // Example with hardcoded email
        String emailExample = "BroCode1@gmail.com";
        String exampleUsername = emailExample.substring(0, emailExample.indexOf("@"));
        String exampleDomain = emailExample.substring(emailExample.indexOf("@") + 1);

        System.out.println("\nExample email processing:");
        System.out.println("Username: " + exampleUsername);
        System.out.println("Domain: " + exampleDomain);

        sc.close();
    }
}
