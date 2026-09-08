package maths;

import java.util.*;

public class nCr {
    public static int factorial() {

        Scanner sc = new Scanner(System.in);

        int a = 1, b = 1, c = 1, d = 1;

        System.out.println("Enter a number for n value: ");
        int n = sc.nextInt();

        System.out.println("Enter a number for r value: ");
        int r = sc.nextInt();

        if (r > n) {
            System.out.println("r cannot be greater than n. Please enter valid values.");
            sc.close();
            return 1;
        }
        for (int i = 1; i <= n; i++) {
            a *= i;
        }
        System.out.println("Factorial of " + n + " is: " + a);

        for (int i = 1; i <= r; i++) {
            b *= i;
        }
        System.out.println("Factorial of " + r + " is: " + b);

        // (n-r)!
        c = n - r;
        for (int i = 1; i <= c; i++) {
            d *= i;
        }
        System.out.println("Factorial of " + c + " is: " + d);

        int output = a / (b * d);
        System.out.println("nCr is: " + output);

        sc.close();
        return output;
    }

    public static void main(String args[]) {
        factorial();
    }
}
