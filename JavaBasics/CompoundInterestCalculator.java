package java_essentials.JavaBasics;

import java.util.Scanner;

public class CompoundInterestCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double principal, rate, amount;
        int timesCompounded, years;

        System.out.print("Enter the principal amount: ");
        principal = sc.nextDouble();

        System.out.print("Enter the interest rate (in %): ");
        rate = sc.nextDouble() / 100;

        System.out.print("Enter the number of times compounded per year: ");
        timesCompounded = sc.nextInt();

        System.out.print("Enter the number of years: ");
        years = sc.nextInt();

        // Compound Interest formula: A = P * (1 + r/n)^(n*t)
        amount = principal * Math.pow(1 + rate / timesCompounded, timesCompounded * years);

        System.out.printf("The amount after %d years is: $%.2f%n", years, amount);

        sc.close();
    }
}
