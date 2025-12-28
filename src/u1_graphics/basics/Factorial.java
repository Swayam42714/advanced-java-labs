package u1_graphics.basics;

import java.util.Scanner;

public class Factorial {
    // Recursive method
    public static long factorialRecursive(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * factorialRecursive(n - 1);
    }

    // Iterative method
    public static long factorialIterative(int n) {
        long result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    public static void find() {
        Scanner sc = new Scanner(System.in);

        // Input number
        System.out.print("Enter a non-negative integer: ");
        int num = sc.nextInt();

        if (num < 0) {
            System.out.println("u1_graphics.basics.Factorial is not defined for negative numbers.");
        } else {
            // Using iterative method
            System.out.println("u1_graphics.basics.Factorial of " + num + " (Iterative): " + factorialIterative(num));

            // Using recursive method
            System.out.println("u1_graphics.basics.Factorial of " + num + " (Recursive): " + factorialRecursive(num));
        }

        sc.close();
    }
}
