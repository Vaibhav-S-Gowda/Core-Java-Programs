package programs;

import java.util.Arrays;

/**
 * Clarifies common Java language myths versus facts according to the Java Language Specification (JLS).
 *
 * Concepts Addressed:
 * - Myth 1: Primitive `char` cannot be assigned directly to an `int` variable.
 *   Fact: `char` in Java is a 16-bit unsigned integer (Unicode code point), allowing implicit widening primitive conversion to `int`.
 * - Myth 2: Printing an array object directly with `System.out.println(arr)` prints its elements.
 *   Fact: Arrays inherit `Object.toString()`, printing the class type descriptor + `@` + hex hashCode.
 *   `Arrays.toString()` must be used for formatted element printing.
 * - Myth 3: Declaring `int[] x` behaves differently from `int x[]`.
 *   Fact: Both syntaxes are valid in Java, though `int[] x` is preferred for clean type separation.
 */
public class Myths {

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("        Unit 1: Java Myths vs Language Facts       ");
        System.out.println("==================================================");

        // Myth 1: Implicit char to int widening promotion
        char letter = 'k';
        int asciiValue = letter; // Implicit widening conversion (JLS 5.1.2)
        System.out.println("\n[Myth 1] Character Type Promotion:");
        System.out.println(" - Assigned char value       : '" + letter + "'");
        System.out.println(" - Promoted int (Unicode/ASCII): " + asciiValue);

        // Myth 2: Array printing mechanics
        int[] numbers = {10, 20, 30, 40, 50};
        System.out.println("\n[Myth 2] Array toString() Output:");
        System.out.println(" - Default Object.toString()  : " + numbers);
        System.out.println(" - Utility Arrays.toString()  : " + Arrays.toString(numbers));

        // Myth 3: Array declaration syntax comparison
        int[] C_Style_Preferred = {1, 2, 3};
        int Java_Style_Alternative[] = {4, 5, 6};
        System.out.println("\n[Myth 3] Declaration Syntax Equivalency:");
        System.out.println(" - Preferred syntax (`int[] x`): " + Arrays.toString(C_Style_Preferred));
        System.out.println(" - Alternative syntax (`int x[]`): " + Arrays.toString(Java_Style_Alternative));
        System.out.println("==================================================");
    }
}
