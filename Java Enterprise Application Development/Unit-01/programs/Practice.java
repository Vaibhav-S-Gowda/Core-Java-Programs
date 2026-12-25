package programs;

/**
 * Demonstrates Java source file structure and compilation rules.
 *
 * Rules Demonstrated:
 * 1. A single Java source file (`.java`) can contain multiple non-public top-level classes.
 * 2. At most ONE class in a source file can be declared `public`.
 * 3. The name of the `public` class MUST strictly match the outer filename (`Practice.java` -> `public class Practice`).
 */
class ClassA {
    public static void display() {
        System.out.println(" - Message dispatched from package-private ClassA");
    }
}

class ClassB {
    public static void display() {
        System.out.println(" - Message dispatched from package-private ClassB");
    }
}

public class Practice {

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("   Unit 1: Multiple Classes Source File Practice   ");
        System.out.println("==================================================");

        System.out.println("\nInvoking static helper methods from package-private classes:");
        ClassA.display();
        ClassB.display();

        System.out.println("\nKey Rule:");
        System.out.println(" - Practice.java contains Practice (public), ClassA, and ClassB.");
        System.out.println(" - Compilation produces Practice.class, ClassA.class, and ClassB.class.");
        System.out.println("==================================================");
    }
}
