package java_essentials.JavaBasics;

import java.util.Scanner;

public class NestedLoops {

    public static void main(String[] args) {

        // ===========================
        // SIMPLE NESTED LOOP EXAMPLE
        // ===========================
        System.out.println("Printing numbers 1 to 9, three times:");
        for (int i = 0; i < 3; i++) {
            for (int j = 1; j <= 9; j++) {
                System.out.println(j);
            }
        }

        // ===========================
        // CUSTOM MATRIX PATTERN
        // ===========================
        Scanner sc = new Scanner(System.in);

        System.out.print("\nEnter the number of rows: ");
        int rows = sc.nextInt();

        System.out.print("Enter the number of columns: ");
        int cols = sc.nextInt();

        System.out.print("Enter the symbol to fill: ");
        char fillSymbol = sc.next().charAt(0);

        System.out.println("\nGenerated pattern:");
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                System.out.print(fillSymbol);
            }
            System.out.println();
        }

        sc.close();
    }
}
