package java_essentials.WrapperClasses;

public class Main {
    public static void main(String[] args) {

        /* 
         * Wrapper Classes = Allow primitive types (int, char, double, boolean)
         *                   to be used as objects. "Wrap them in an object".
         *                   Useful for Collections, Generics, and static methods.
         */

        // ===== Deprecated ways to create wrapper objects =====
        // Integer a = new Integer(123);
        // Double b = new Double(12.95);
        // Character c = new Character('$');
        // Boolean d = new Boolean(true);

        // ===== Modern way: Autoboxing =====
        Integer a = 123;        // int -> Integer
        Double b = 12.97;       // double -> Double
        Character c = '$';      // char -> Character
        Boolean d = true;       // boolean -> Boolean

        // ===== Unboxing ===== (convert object back to primitive)
        int x = a;
        double y = b;
        char z = c;
        boolean flag = d;

        System.out.println("Autoboxed and Unboxed values:");
        System.out.println(x + ", " + y + ", " + z + ", " + flag);

        // ===== Converting to Strings =====
        String strA = Integer.toString(123);
        String strB = Double.toString(3.14);
        String strC = Character.toString('@');
        String strD = Boolean.toString(false);

        String combined = strA + strB + strC + strD;
        System.out.println("Combined Strings: " + combined);

        // ===== Parsing from Strings =====
        int intVal = Integer.parseInt("123");
        double doubleVal = Double.parseDouble("3.14");
        char charVal = "Pizza".charAt(0);
        boolean boolVal = Boolean.parseBoolean("true");

        System.out.println("Parsed values: " + intVal + ", " + doubleVal + ", " + charVal + ", " + boolVal);

        // ===== Character Utility Methods =====
        char letter = 'a';
        System.out.println("Is letter? " + Character.isLetter(letter));
        System.out.println("Is uppercase? " + Character.isUpperCase(letter));
    }
}
