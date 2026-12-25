package programs;

import java.util.Arrays;

/**
 * Explores Java array reflection, runtime class type descriptors,
 * and character array printing behavior.
 *
 * Concepts Demonstrated:
 * 1. Runtime Class Names: Java represents arrays as objects with encoded type names
 *    (e.g., `[[I` for 2D int array, `[Ljava.lang.String;` for String array, `[C` for char array).
 * 2. PrintStream Overloading: `System.out.println(char[])` prints character contents directly,
 *    whereas string concatenation (`"" + charArray`) forces fallback to `Object.toString()`.
 * 3. Default Array Contents: Default values for reference arrays (`null`) vs primitive arrays.
 */
public class ArrayClass {

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("   Unit 1: Array Reflection & Type Exploration    ");
        System.out.println("==================================================");

        // Instantiating sample arrays
        int[][] intArray = new int[0][7];
        String[] stringArray = new String[5];
        char[] charArray = {'J', 'a', 'v', 'a', ' ', 'E', 'A', 'D'};

        // 1. Runtime Class Names (Type Descriptors)
        System.out.println("\n[1] Runtime Class Type Descriptors:");
        System.out.println(" - 2D int array (int[][])     : " + intArray.getClass().getName());
        System.out.println(" - String array (String[])    : " + stringArray.getClass().getName());
        System.out.println(" - Char array (char[])        : " + charArray.getClass().getName());

        // 2. Character Array Printing Behavior
        System.out.println("\n[2] Character Array Printing Behavior:");
        System.out.print(" - Direct PrintStream (char[]) : ");
        System.out.println(charArray); // Calls PrintStream.println(char[])
        System.out.println(" - String Concatenation        : " + charArray); // Calls Object.toString()

        // 3. Array Element Inspection via Arrays.toString()
        System.out.println("\n[3] Array Content Inspection:");
        System.out.println(" - Default String[] elements   : " + Arrays.toString(stringArray));
        System.out.println(" - Formatted char[] elements   : " + Arrays.toString(charArray));
        System.out.println("==================================================");
    }
}
