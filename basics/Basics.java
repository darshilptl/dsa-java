package basics;

import java.util.*;

public class Basics {

    public static void main(String[] args) {

        // Print Hello, Java! to the console
        System.out.println("Hello, Java!");

        // Type Casting or Narrowing or Explicit
        char ch = 'A';
        int number = ch;
        System.out.println(number);

        // string varible
        String name = "Darshil";
        System.out.println(name);

        // sum of two numbers
        int a = 10;
        int b = 5;
        System.out.println(sum(a, b));

        inputMethods(); // Call the method to demonstrate input handling

    }

    public static void inputMethods() {

        // Initialize a Scanner to read user input
        Scanner sc = new Scanner(System.in);

        // Prompt the user to enter their name
        System.out.println("Enter Your name:");
        // nextLine() is used to read a full line of text including spaces
        String name = sc.nextLine(); // Read user input for name
        System.out.println("Hello, " + name + "!");

        System.out.println("Enter a single character:");
        // next().charAt(0) is used to read a single character
        char singleChar = sc.next().charAt(0); // Read user input for a single character
        System.out.println("You entered the single character: " + singleChar);

        System.out.println("Enter a boolean value (true/false):");
        // nextBoolean() is used to read a boolean value eg: true, false
        boolean booleanValue = sc.nextBoolean(); // Read user input for a boolean value
        System.out.println("You entered the boolean value: " + booleanValue);

        System.out.println("Enter an integer:");
        // nextInt() is used to read an integer value eg: 5, 10, 100
        int number = sc.nextInt(); // Read user input for an integer
        System.out.println("You entered the number: " + number);

        System.out.println("Enter a floating-point number:");
        // nextFloat() is used to read a floating-point number eg: 5.5, 10.2
        float floatNumber = sc.nextFloat(); // Read user input for a floating-point number
        System.out.println("You entered the floating-point number: " + floatNumber);

        System.out.println("Enter a double-precision number:");
        // nextDouble() is used to read a double-precision floating-point number eg:
        // 5.55555, 10.123456
        double doubleNumber = sc.nextDouble(); // Read user input for a double-precision number
        System.out.println("You entered the double-precision number: " + doubleNumber);

        System.out.println();

        sc.close(); // Close the scanner to prevent resource leaks
    }

    public static int sum(int a, int b) {
        return a + b;
    }
}
