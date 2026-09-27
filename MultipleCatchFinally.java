import java.util.Scanner;

public class MultipleCatchFinally {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] numbers = {10, 20, 30, 40, 50};

        try {
            // Accept user input
            System.out.print("Enter array index: ");
            int index = sc.nextInt();

            System.out.print("Enter divisor: ");
            int divisor = sc.nextInt();

            // Attempt division
            int result = numbers[index] / divisor;

            System.out.println("Result = " + result);
        }

        // Handles division by zero
        catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero.");
        }

        // Handles invalid array index
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Invalid array index.");
        }

        // Always executes
        finally {
            System.out.println(" Program finished.");
            sc.close();
        }
    }
}