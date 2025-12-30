package java_essentials.JavaBasics;

public class BreakAndContinue {

    public static void main(String[] args) {

        // break    = exits the loop
        // continue = skips the current iteration of a loop

        for (int i = 0; i <= 10; i++) {

            if (i == 5) {
                System.out.println(i);
                continue;
            }

            System.out.println(i);

            for (int j = 0; j < i; j++) {
                if (i == j) {
                    System.out.println(i);
                    System.out.println(j);
                    break;
                }
            }
        }
    }
}
