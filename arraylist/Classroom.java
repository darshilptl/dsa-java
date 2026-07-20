package arraylist;

import java.util.*;

public class Classroom {

    // Print Reverese of an ArrayList
    public static void reverese(ArrayList<Integer> list) {
        for (int i = list.size() - 1; i >= 0; i--) {
            System.out.print(list.get(i) + " ");
        }
        System.out.println();
    }

    // Find Max number from an ArrayList
    public static void maxnum(ArrayList<Integer> list) {
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < list.size(); i++) {
            if (max < list.get(i)) {
                max = list.get(i);
            }
            // Second way
            // max = Math.max(max, list.get(i));
        }
        System.out.println("Max number = " + max);
    }

    // Swap element in ArrayList
    public static void swap(ArrayList<Integer> list, int idx1, int idx2) {
        // swap
        int temp = list.get(idx1);
        list.set(idx1, list.get(idx2));
        list.set(idx2, temp);
    }

    public static void basicofArrayList(ArrayList<Integer> list) {
        // Adding element at particular index
        list.add(2, 10);

        // Get element O(1)
        list.get(2);

        // Remove element - O(n)
        list.remove(2);

        // Set element at index - O(n)
        list.set(2, 10);

        // contains element
        System.out.println(list.contains(5));
        System.out.println(list.contains(6));

        // Finding out size of an ArrayList
        list.size();
        System.out.println(list.size());
    }

    // ArrayList is an in-built and linear data structure
    public static void main(String[] args) {

        // Defining ArraList
        ArrayList<Integer> list = new ArrayList<>(); // Integer typed ArrayList

        // Add element - O(1)
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        System.out.println(list);

        Collections.sort(list); // ascending
        System.out.println(list);

        Collections.sort(list, Collections.reverseOrder()); // decending
        System.out.println(list);

        // Swapping element
        int idx1 = 1;
        int idx2 = 3;
        swap(list, idx1, idx2);
        // System.out.println(list);

        // Print Reverese ArrayList
        // reverese(list);

        // Max Numver from ArrayList
        // maxnum(list);
    }
}
