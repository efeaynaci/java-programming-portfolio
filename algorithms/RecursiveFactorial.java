import java.util.Scanner;

/** Computes n! recursively for a number read from standard input. */
public class RecursiveFactorial {

    // Returns n! for 0 <= n <= 20 (the largest factorial that fits in a long).
    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative");
        }
        if (n <= 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number (0-20): ");
        int n = scanner.nextInt();
        scanner.close();

        if (n < 0 || n > 20) {
            System.out.println("Please enter a number between 0 and 20.");
            return;
        }
        System.out.println(n + "! = " + factorial(n));
    }
}
