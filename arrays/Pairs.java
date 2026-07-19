package arrays;

public class Pairs {

    // Finding out pairs of an array.
    // First loop iterate array to index 0 to end. Assign that current index of an array to curr integer. In inner loop print element from i + 1 to arr.length.
    public static void pairsArray(int arr[]) {
        int tp = 0;
        for (int i = 0; i < arr.length; i++) {
            int curr = arr[i];
            for (int j = i + 1; j < arr.length; j++) {
                System.out.print("(" + curr + "," + arr[j] + ")");
                tp++;
            }
            System.out.println();
        }
        System.out.println("Total pairs of an array = " + tp);
    }

    public static void main(String[] args) {
        int arr[] = { 2, 3, 4, 5, 6 };
        pairsArray(arr);
    }
}
