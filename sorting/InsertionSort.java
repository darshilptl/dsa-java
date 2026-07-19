package sorting;

public class InsertionSort {

    // InsertionSort -
    // Pick an element (from unsorted part) and place in the right position in sorted part
    
    public static void insertionSort(int arr[]){
        for ( int i = 1; i < arr.length; i++){
            int curr = i;
            int prev = i-1;
            // finding out the correct position to insert
            while (prev >=0 && arr[prev] > curr) {
                arr[prev+1] = arr[prev];
                prev--;
            }
            // insertion
            arr[prev+1] = curr;
        }
    }

    // print sorted array
     public static void printArr(int arr[]) {
        for (int i : arr) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int arr[] = { 5, 4, 2, 1, 3 };
        insertionSort(arr);
        printArr(arr);
    }
}
