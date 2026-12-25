public class UncheckedExceptionExample extends Object{
    public static void main(String...a) {
        try {
             int data = 100/0;
        } catch (ArithmeticException e) {
            System.out.println("Division by zero is not allowed");
        }
    }
}
