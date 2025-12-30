package java_essentials.JavaBasics;

public class TernaryOperator {
    public static void main(String[] args) {

        // Example 1: Pass or Fail
        int score = 70;
        String passOrFail = (score >= 60) ? "PASS" : "FAIL";
        System.out.println("Score result: " + passOrFail);

        // Example 2: Even or Odd
        int number = 12;
        String evenOrOdd = (number % 2 == 0) ? "EVEN" : "ODD";
        System.out.println("Number " + number + " is: " + evenOrOdd);

        // Example 3: Time of Day
        int hrs = 9;
        String timeOfDay = (hrs < 12) ? "A.M" : "P.M";
        System.out.println("Time of day: " + timeOfDay);

        // Example 4: Tax Rate
        int income = 60000;
        double taxRate = (income >= 40000) ? 0.25 : 0.15;
        System.out.println("Tax rate for income $" + income + ": " + taxRate);

        // Equivalent if-else for pass/fail
        if (score >= 60) {
            System.out.println("Equivalent if-else: PASS");
        } else {
            System.out.println("Equivalent if-else: FAIL");
        }
    }
}
