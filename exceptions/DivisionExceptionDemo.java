import java.util.Scanner;

public class DivisionExceptionDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            // Accept two integers from the user
            System.out.print("Enter the numerator (integer): ");
            int numerator = scanner.nextInt();

            System.out.print("Enter the denominator (integer): ");
            int denominator = scanner.nextInt();

            // Risky operation: triggers ArithmeticException if denominator is 0
            int result = numerator / denominator;
            System.out.println("Result: " + result);

        } catch (ArithmeticException e) {
            // Handles division by zero
            System.out.println("Exception Caught: Cannot divide by zero (" + e.getMessage() + ").");

        } finally {
            // Always executes regardless of whether an exception occurred
            System.out.println("Finally Block Executed: Closing Scanner resource.");
            scanner.close();
        }

        System.out.println("Program continues normally after exception handling.");
    }
}