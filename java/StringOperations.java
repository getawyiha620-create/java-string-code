

import java.util.Arrays;

public class StringOperations {
    public static void main(String[] args) {
        // 1. String Creation
        String str1 = "Hello";
        String str2 = new String("World");
        String str3 = "   Java Programming   ";

        System.out.println("String 1: " + str1);
        System.out.println("String 2: " + str2);

        // 2. String Concatenation
        String concatStr = str1 + " " + str2;
        System.out.println("\nConcatenated: " + concatStr);
        System.out.println("Using concat(): " + str1.concat(" ").concat(str2));

        // 3. String Length
        System.out.println("\nLength of str1: " + str1.length());

        // 4. Character Extraction
        System.out.println("Character at index 1 in str1: " + str1.charAt(1));

        // 5. String Comparison
        System.out.println("\nIs str1 equal to \"Hello\"? " + str1.equals("Hello"));
        System.out.println("Is str1 equal to \"hello\" (case insensitive)? " + str1.equalsIgnoreCase("hello"));

        // 6. Substring
        System.out.println("\nSubstring of str2 (0-3): " + str2.substring(0, 3));

        // 7. Case Conversion
        System.out.println("Uppercase str1: " + str1.toUpperCase());
        System.out.println("Lowercase str2: " + str2.toLowerCase());

        // 8. Trim (Removing whitespace)
        System.out.println("\nOriginal str3: '" + str3 + "'");
        System.out.println("Trimmed str3: '" + str3.trim() + "'");

        // 9. Replace
        String replaced = str3.trim().replace("Java", "Python");
        System.out.println("Replaced 'Java' with 'Python': " + replaced);

        // 10. Split
        String sentence = "Apple,Banana,Orange,Grape";
        String[] fruits = sentence.split(",");
        System.out.println("\nSplitting '" + sentence + "': " + Arrays.toString(fruits));

        // 11. String Builder (Mutable String)
        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" World");
        sb.reverse();
        System.out.println("\nStringBuilder reversed: " + sb.toString());
    }
}
