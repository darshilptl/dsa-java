package basics;

import java.util.*;

public class Loops {

    public static void main(String[] args) {
        // Called any Loop class which you want to execute
    }

}

class LoopsConcepts {
    public static void main(String[] args) {

        // For Loop
        System.out.println("For Loop:");
        for (int i = 1; i <= 5; i++) {
            System.out.println("Iteration " + i);
        }

        // Enhanced For Loop (For-Each Loop)
        System.out.println("\nEnhanced For Loop:");
        int[] numbers = { 1, 2, 3, 4, 5 };
        for (int num : numbers) {
            System.out.println("Iteration " + num);
        }

        // While Loop
        System.out.println("\nWhile Loop:");
        int j = 1;
        while (j <= 5) {
            System.out.println("Iteration " + j);
            j++;
        }

        // Do-While Loop
        System.out.println("\nDo-While Loop:");
        int k = 1;
        do {
            System.out.println("Iteration " + k);
            k++;
        } while (k <= 5);

    }
}

class NestedForLoopQuestion {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Print pattern using nested for loops
        System.out.println("Enter number of rows for the pattern:");
        int rows = sc.nextInt();
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        sc.close();
    }
}

class ForLoopQuestion {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Print even number for first 1 to n number
        System.out.println("Enter a number n to print even numbers from 1 to n:");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }

        // Print sum of first n natural number
        System.out.println("Enter a number n to print sum of n numbers:");
        int s = sc.nextInt();
        int sum = 0;
        for (int i = 1; i <= s; i++) {
            sum += i;
        }
        System.out.println("Sum of first " + s + " natural numbers is: " + sum);

        // Print Reversed number of first n natural number using for loop
        System.out.println("Enter a number to print it reversed:");
        int r = sc.nextInt();
        for (int i = r; i > 0; i /= 10) {
            int digit = i % 10;
            System.out.print(digit);
        }

        sc.close();
    }
}

class WhileLoopsQuestion {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Print even number for first 1 to n number
        System.out.println("Enter a number n to print even numbers from 1 to n:");
        int n = sc.nextInt();
        int i = 1;
        while (i <= n) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
            i++;
        }

        // Print sum of first n natural number
        System.out.println("Enter a number n to print sum of first numbers from 1 to n:");
        int s = sc.nextInt();
        int sum = 0;
        int j = 1;
        while (j <= s) {
            sum += j;
            j++;
        }
        System.out.println(sum);

        // Print Reversed number of first n natural number
        System.out.println("Enter a number to print it reversed:");
        int r = sc.nextInt();
        int reversed = 0;
        while (r != 0) {
            int digit = r % 10;
            reversed = reversed * 10 + digit;
            r /= 10;
        }
        System.out.println("Reversed number is: " + reversed);

        sc.close();

    }
}

class DoWhileLoopQuestion {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Print even number for first 1 to n number
        System.out.println("Enter a number n to print even numbers from 1 to n:");
        int n = sc.nextInt();
        int i = 0;
        do {
            if (i % 2 == 0) {
                System.out.println(i);
            }
            i++;
        } while (i <= n);

        // Print sum of first n natural number
        System.out.println("Enter a number n to print sum of first numbers from 1 to n:");
        int s = sc.nextInt();
        int sum = 0;
        int j = 0;
        do {
            sum += j;
            j++;
        } while (j <= s);
        System.out.println(sum);

        // Print Reversed number of first n natural number using for loop
        System.out.println("Enter a number to print it reversed:");

        int r = sc.nextInt();
        int reversed = 0;
        do {
            int digit = r % 10;
            reversed = reversed * 10 + digit;
            r /= 10;
        } while (r != 0);
        System.out.println("Reversed number is: " + reversed);

        // Check user input number is 10 or not if not keep asking user to enter number
        // until user enters 10.
        int number;
        int guess = 10;

        System.out.println("Guess a number between 1 and 10:");

        do {
            number = sc.nextInt();

            if (number < 1 || number > 10) {
                System.out.println(" Number out of range (1–10). Try again:");
            } else if (number != guess) {
                System.out.println("Wrong number. Try again:");
            }

        } while (number != guess);

        System.out.println("🎉 Congratulations! You've entered 10.");

        sc.close();
    }
}
