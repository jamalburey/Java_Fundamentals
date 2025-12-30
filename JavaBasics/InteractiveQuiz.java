package java_essentials.JavaBasics;

import java.util.Scanner;

public class InteractiveQuiz {

    public static void main(String[] args) {

        // JAVA QUIZ GAME

        String[] questions = {
            "What is the main function of a router?",
            "What year was Facebook launched?",
            "What was the profession of Muhammad Ali?",
            "What is the first programming language invented?"
        };

        String[][] options = {
            {"1. Storing Files", "2. Encrypting Files", "3. Direct Network Traffic"},
            {"1. 1918", "2. 1909", "3. 2003"},
            {"1. Boxer", "2. Cook", "3. Runner"},
            {"1. COBOL", "2. C", "3. Fortran"}
        };

        int[] key = {3, 3, 1, 3};
        int score = 0;

        Scanner sc = new Scanner(System.in);

        System.out.println("\n*****************************");
        System.out.println("Welcome to the JAVA QUIZ GAME");
        System.out.println("*****************************\n");

        for (int i = 0; i < questions.length; i++) {
            System.out.println(questions[i]);

            for (String option : options[i]) {
                System.out.println(option);
            }

            System.out.print("\nPlease enter your guess (1-3): ");
            int guess = sc.nextInt();

            if (guess == key[i]) {
                System.out.println("CORRECT!\n");
                score++;
            } else {
                System.out.println("INCORRECT!\n");
            }
        }

        System.out.printf("Your final score is: %d/%d%n", score, key.length);

        sc.close();
    }
}
