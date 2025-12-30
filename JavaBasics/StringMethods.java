package java_essentials.JavaBasics;

public class StringMethods {
    public static void main(String[] args) {

        String name = "    Jamal Burey  ";

        System.out.println("Original name: '" + name + "'");

        // 1. Trim whitespace
        name = name.trim();
        System.out.println("After trim(): '" + name + "'");

        // 2. Get length
        int length = name.length();
        System.out.println("Length: " + length);

        // 3. Access character at index
        char firstChar = name.charAt(0);
        System.out.println("First character: " + firstChar);

        // 4. Find first and last occurrence of 'a'
        int firstA = name.indexOf('a');
        int lastA = name.lastIndexOf('a');
        System.out.println("First index of 'a': " + firstA);
        System.out.println("Last index of 'a': " + lastA);

        // 5. Convert to uppercase and lowercase
        String upperName = name.toUpperCase();
        String lowerName = name.toLowerCase();
        System.out.println("Uppercase: " + upperName);
        System.out.println("Lowercase: " + lowerName);

        // 6. Replace characters
        String replacedName = name.replace('a', 'e');
        System.out.println("After replacing 'a' with 'e': " + replacedName);

        // 7. Check if name contains a space
        if (name.contains(" ")) {
            System.out.println("The name contains a space.");
        } else {
            System.out.println("The name does not contain any spaces.");
        }

        // 8. Check if the name is equal to "password" (case-insensitive)
        if (name.equalsIgnoreCase("password")) {
            System.out.println("The name cannot be 'password'.");
        } else {
            System.out.println("The name is valid.");
        }
    }
}
