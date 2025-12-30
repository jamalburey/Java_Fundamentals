package java_essentials.JavaBasics;

public class Methods {

    public static void main(String[] args) {

        // ===========================
        // VARIABLES
        // ===========================
        String name = "Bro";
        int age = 14;

        // ===========================
        // METHOD CALLS
        // ===========================
        happyBirthday(name, age);

        double result = squared(3);
        System.out.println("Squared: " + result);

        double result2 = cubed(result);
        System.out.println("Cubed: " + result2);

        String fullName = getFullName("Jamal", "Burey");
        System.out.println("Full Name: " + fullName);

        if (ageCheck(age)) {
            System.out.println("You are allowed to sign up because you are of age.");
        } else {
            System.out.println("You must be 18 years or older to sign up.");
        }
    }

    // ===========================
    // METHODS
    // ===========================

    // Prints a Happy Birthday message
    static void happyBirthday(String name, int age) {
        System.out.println("\nHappy Birthday to you!");
        System.out.println("Happy Birthday to you!");
        System.out.printf("Happy Birthday dear %s!\n", name);
        System.out.printf("You are %d years old\n", age);
        System.out.println("Happy Birthday to you\n");
    }

    // Returns the square of a number
    static double squared(double number) {
        return number * number;
    }

    // Returns the cube of a number
    static double cubed(double number) {
        return number * number * number;
    }

    // Combines first and last name
    static String getFullName(String firstName, String lastName) {
        return firstName + " " + lastName;
    }

    // Checks if age is 18 or older
    static boolean ageCheck(int age) {
        return age >= 18;
    }
}
