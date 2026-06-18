import java.util.Scanner;
import java.util.InputMismatchException;

public class main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            // Take input from user
            System.out.print("Enter first integer: ");
            int a = sc.nextInt();

            System.out.print("Enter second integer: ");
            int b = sc.nextInt();

            // Division operation
            int res = a / b;

            System.out.println("Result: " + res);
        }

        // Handles divide by zero
        catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero.");
        }

        // Handles invalid input (letters, symbols, etc.)
        catch (InputMismatchException e) {
            System.out.println("Error: Please enter valid integers only.");
        }

        // Always executes
        finally {
            sc.close();
            System.out.println("Program terminated.");
        }
    }
}
