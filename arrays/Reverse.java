package arrays;

public class Reverse {

    // To Revern an array pass it to function for swaping for without creating extra array in memory. Because array use funcation by reference.
    // In function create two intger and assign 0th and last index respectivly. After apply swapping logic while first is less than last.
     
    public static int reverseArray(int arr[]) {
        int first = 0;
        int last = arr.length - 1;

        while (first < last) {
            // swap
            int temp = arr[last];
            arr[last] = arr[first];
            arr[first] = temp;

            first++;
            last--;
        }
        return -1;
    }

    public static void main(String[] args) {
        int arr[] = { 2, 3, 4, 5, 6, 7, 8 };
        reverseArray(arr);
        for (int i : arr) {
            System.out.print(i + " ");
        }
    }
}
