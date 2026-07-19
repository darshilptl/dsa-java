package arrays;

public class Largestnum {

    // To find out largest and smallest number we assigned -infinity and + infinity  respectivly and compare with every element of array if number is larger or smaller than element than assign that to our largest and smallest integer and return it.

    public static int getLargest(int num[]) {

        int largest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;

        for (int i = 0; i < num.length; i++) {
            if (largest < num[i]) {
                largest = num[i];
            }
            if (smallest > num[i]) {
                smallest = num[i];
            }

        }

        // Return this to find out smallest one.
        // return smallest;
        return largest;
    }

    public static void main(String args[]) {
        int num[] = { 2, 3, 4, 5, 6, 7 };
        System.out.println("Largest number is " + getLargest(num));
    }
}
