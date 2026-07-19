package sorting;

public class BubbleSort {

    // bubble sorting algorithm -
    // Large elements came to the end of array by swapping with adjacent elements.
    // time complexity - O(n^2)

    public static void bubbleSort(int arr[]) {
        // !* if array is sorted try to get O(n)..
        
        for (int turn = 0; turn < arr.length - 1; turn++) {
            for (int j = 0; j < arr.length - 1 - turn; j++) {
                if (arr[j] > arr[j + 1]) {
                    // swaping largest element
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // printing sorted array function
    public static void printArr(int arr[]) {
        for (int i : arr) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int arr[] = { 5, 4, 2, 1, 3 };
        bubbleSort(arr);
        printArr(arr);
    }
}
