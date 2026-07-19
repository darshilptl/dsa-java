package arrays;

// import java.util.*;
import java.util.Scanner;

public class Array {

    // dataTypes arrayName[] = new dataType[size];
    public static void main(String args[]) {

        int arr[] = new int[5];
        arr[0] = 1;
        arr[1] = 2;
        arr[2] = 3;
        arr[3] = 4;
        arr[4] = 5;
        System.out.println(arr[1]); // 2

        // Array Initialization
        int arr1[] = { 1, 2, 3, 4, 5 };
        System.out.println(arr1[1]); // 2

        // Array Length
        System.out.println(arr1.length); // 5

        // Array Traversal
        for (int i = 0; i < arr1.length; i++) {
            System.out.println(arr1[i]);
        }

        // Enhanced For Loop
        for (int i : arr1) {
            System.out.println(i);
        }

        // Array of Objects
        String str[] = new String[5];
        str[0] = "Hello";
        str[1] = "World";
        str[2] = "Java";
        str[3] = "Programming";
        str[4] = "Language";
        System.out.println(str[4]); // Programming

        // Array of Objects Initialization
        String str1[] = { "Hello", "World", "Java", "Programming", "Language" };
        System.out.println(str1); // Hello
        // Print entire array as a string
        // System.out.println(Array.toString(str1));

        String nullValue[] = new String[5];
        System.out.println(nullValue[2]); // null

        // Array of Objects Traversal
        for (String s : str1) {
            System.out.println(s);
        }

         // Creating a 2D array
        Scanner sc = new Scanner(System.in);
        int array[][] = new int[3][3];
        int n = 3;
        int m = 3;

        // Taking input from user
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                array[i][j] = sc.nextInt(); // Taking input from user
            }
        }
        // Output the 2D array
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();

    }
}
