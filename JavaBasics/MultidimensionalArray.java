package java_essentials.JavaBasics;

public class MultidimensionalArray {

    public static void main(String[] args) {

        // ===========================
        // 2D ARRAY EXAMPLE: GROCERIES
        // ===========================
        // 2D Array = an array where each element is itself an array
        // Useful for storing a matrix of data

        String[] fruits = {"apple", "orange", "plum"};
        String[] vegetables = {"potato", "carrot", "broccoli"};
        String[] meats = {"steak", "chicken", "goat"};

        String[][] groceries = {
                fruits,
                vegetables,
                meats
        };

        // Modify elements directly
        groceries[0][0] = "pineapple";  // fruits[0]
        groceries[1][0] = "starch";     // vegetables[0]

        System.out.println("Grocery List:");
        for (String[] category : groceries) {
            for (String item : category) {
                System.out.print(item + " ");
            }
            System.out.println();
        }

        // ===========================
        // 2D ARRAY EXAMPLE: TELEPHONE KEYPAD
        // ===========================
        char[][] telephone = {
                {'1', '2', '3'},
                {'4', '5', '6'},
                {'7', '8', '9'},
                {'*', '0', '#'}
        };

        System.out.println("\nTelephone Keypad:");
        for (char[] row : telephone) {
            for (char key : row) {
                System.out.print(key + " ");
            }
            System.out.println();
        }
    }
}
