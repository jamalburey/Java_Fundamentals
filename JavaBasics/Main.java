package java_essentials.JavaBasics;

public class Main {

    public static void main(String[] args) {

        // ===========================
        // TEST PRINT LN SECTION
        // ===========================
        System.out.println("\n== TEST PRINT LN SECTION ==");

        System.out.println("This is a test print for Java");
        System.out.println("This is a second print line test for Java");
        System.out.println("This is a third print line test for Java");

        /*
         * Multi-line comment example
         * Variables, primitives, and references explained below
         */

        // ===========================
        // TEST INTEGER DATA TYPE
        // ===========================
        System.out.println("\n== TEST INTEGER DATA TYPE SECTION ==");

        int age = 30;
        int year = 2025;

        System.out.println(age);
        System.out.println("The year is " + year);

        // ===========================
        // TEST DOUBLE DATA TYPE
        // ===========================
        System.out.println("\n== TEST DOUBLE DATA TYPE SECTION ==");

        double price = 23999.99;
        System.out.println("$ " + price);

        // ===========================
        // TEST CHAR DATA TYPE
        // ===========================
        System.out.println("\n== TEST CHAR DATA TYPE SECTION ==");

        char grade = 'A';
        char symbol = '!';
        char currency = '$';

        System.out.println("HURRY" + symbol);

        // ===========================
        // TEST BOOLEAN DATA TYPE
        // ===========================
        System.out.println("\n== BOOLEAN TEST DATA TYPE SECTION ==");

        boolean isStudent = true;
        boolean forSale = false;

        System.out.println(isStudent);

        // ===========================
        // TEST IF STATEMENTS
        // ===========================
        System.out.println("\n== TEST IF STATEMENTS ==");

        if (isStudent) {
            System.out.println("You are a student");
        } else {
            System.out.println("You are not a student");
        }

        // ===========================
        // STRING VARIABLES
        // ===========================
        String name = "Jamal Burey";
        String email = "fake123@gmail.com";
        String car = "Pickup Truck";
        String color = "Matte Green";
        String netWorth = "12 million dollars";

        System.out.println("Hello " + name);
        System.out.println("You are " + age + " years old");
        System.out.println("Your net worth is " + netWorth);
        System.out.println("Your average letter grade is " + grade);
        System.out.println("Your email is " + email);
        System.out.println("Your car choice is a " + color + " " + year + " " + car);
        System.out.println("The price is " + currency + price);

        if (forSale) {
            System.out.println("There is a " + car + " for sale");
        } else {
            System.out.println("The " + car + " is not for sale");
        }
    }
}
