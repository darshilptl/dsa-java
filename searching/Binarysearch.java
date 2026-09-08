package searching;

public class Binarysearch {

    public static int binarySearch(int number[], int key){

        int start = 0; int end = number.length-1;

        while (start <= end) {

            int mid = ( start + end) / 2;

            // comparisons
            if (number[mid]  == key){ // found
                return mid;
            }

            if (number[mid] < key) { // right
                start = mid+1;                
            }
            else { // left
                end = mid-1;
            }
        }
        return -1;
    }
    
    public static void main ( String args[]){

        int number[] = {2,3,4,5,6,7,8};
        int key = 1;

        System.out.println("Key is at index " + binarySearch(number, key));
    }
}
