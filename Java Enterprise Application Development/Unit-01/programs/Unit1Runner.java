package programs;

import java.util.Scanner;

/**
 * Master CLI Runner for Unit 1 Demonstrations.
 * Provides an interactive menu to execute individual modules or run all Unit 1 programs sequentially.
 */
public class Unit1Runner {

    public static void main(String[] args) {
        if (args.length > 0 && args[0].equalsIgnoreCase("--all")) {
            runAll();
            return;
        }

        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n==================================================");
            System.out.println("  Java Enterprise Application Development: Unit 1  ");
            System.out.println("==================================================");
            System.out.println("1. Array Reflection & Type Exploration (ArrayClass)");
            System.out.println("2. Java Myths vs Facts (Myths)");
            System.out.println("3. Source File Class Rules (Practice)");
            System.out.println("4. Run-Length String Compression (StringCompression)");
            System.out.println("5. Run All Demonstrations");
            System.out.println("0. Exit");
            System.out.print("Select an option [0-5]: ");

            if (!scanner.hasNextInt()) {
                break;
            }

            int choice = scanner.nextInt();
            System.out.println();

            switch (choice) {
                case 1:
                    ArrayClass.main(new String[0]);
                    break;
                case 2:
                    Myths.main(new String[0]);
                    break;
                case 3:
                    Practice.main(new String[0]);
                    break;
                case 4:
                    StringCompression.main(new String[0]);
                    break;
                case 5:
                    runAll();
                    break;
                case 0:
                    System.out.println("Exiting Unit 1 Runner. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid selection. Please choose between 0 and 5.");
            }
        }
    }

    private static void runAll() {
        System.out.println("\n>>> Running All Unit 1 Demonstrations <<<\n");
        ArrayClass.main(new String[0]);
        System.out.println();
        Myths.main(new String[0]);
        System.out.println();
        Practice.main(new String[0]);
        System.out.println();
        StringCompression.main(new String[0]);
    }
}
