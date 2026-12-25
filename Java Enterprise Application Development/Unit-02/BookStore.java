import java.util.Scanner;

public class BookStore {
    public static void main(String[] args) {
        System.out.println("Book Store");
        System.out.println("Enter the number of books that you want to order: ");

        try {
            Scanner scan = new Scanner(System.in);
            int books = Integer.parseInt(scan.nextLine());

            System.out.println(books);
        }
        catch (NumberFormatException e) {
            System.out.println("Numeric values only");
        }
    }
}