package java_essentials.Programs;

import java.util.Scanner;

public class BankingProgram {

    // Java banking program for beginners
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        boolean isRunning = true;
        double balance = 0.00;
        int choice;

        while (isRunning) {

            System.out.println("*****************");
            System.out.println("Welcome to Alcazar Bank");
            System.out.println("*****************");
            System.out.println("1. Show Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");

            System.out.print("Please select from the following (1-4): ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1 -> showBalance(balance);
                case 2 -> balance += deposit();
                case 3 -> balance -= withdraw(balance);
                case 4 -> isRunning = false;
                default -> System.out.println("INVALID CHOICE");
            }
        }

        System.out.println("Thank you for banking with Alcazar!");
    }

    static void showBalance(double balance) {
        System.out.printf("Your balance is $%.2f%n", balance);
    }

    static double deposit() {

        double depositAmount;

        do {
            System.out.print("Please enter your deposit amount ($ USD): ");
            depositAmount = scanner.nextDouble();

            if (depositAmount <= 0) {
                System.out.println("Amount must be greater than zero.");
            }
        } while (depositAmount <= 0);

        return depositAmount;
    }

    static double withdraw(double balance) {

        System.out.print("Enter amount to withdraw: ");
        double amount = scanner.nextDouble();

        if (amount > balance) {
            System.out.println("INSUFFICIENT FUNDS");
            return 0;
        } else if (amount <= 0) {
            System.out.println("Amount must be greater than zero");
            return 0;
        }

        return amount;
    }
}
