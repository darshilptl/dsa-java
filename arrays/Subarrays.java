package arrays;

public class Subarrays {

    // Subarrays - a contiuous part of arrays
    public static void printSubarrays(int array[]) {
        int ts = 0;
        int count = 0;
        for (int i = 0; i < array.length; i++) {
            for (int j = i; j < array.length; j++) {
                for (int k = i; k <= j; k++) {
                    System.out.print(array[k] + " "); // subarrays
                    count += array[k];
                }
                ts++;
                System.out.println();
            }
            System.out.println();
        }
        System.out.println("Total Subarrays " + ts);
        System.out.println("Total sum of Subarrays = " + count);
    }

    // Finding out maximum total sum of all subarrays - O(n^3)
    public static void maxSubarraysSum(int array[]) {
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < array.length; i++) {
            for (int j = i; j < array.length; j++) {
                currSum = 0;
                for (int k = i; k <= j; k++) {
                    // subarray sum
                    currSum += array[k];
                    System.out.println(currSum);
                    if (maxSum < currSum) {
                        maxSum = currSum;
                    }
                }
            }
        }
        System.out.println("max sum = " + maxSum);
    }

    // And finding out minimum and maximum of that sum
    public static void largestSubarraysSum(int array[]) {
        int sum = 0;
        int largetSum = Integer.MIN_VALUE;
        int smallesSum = Integer.MAX_VALUE;

        for (int i = 0; i < array.length; i++) {
            for (int j = i; j < array.length; j++) {
                for (int k = i; k <= j; k++) {
                    sum += array[k];
                    if (largetSum < sum) {
                        largetSum = sum;
                    }
                    if (smallesSum > sum) {
                        smallesSum = sum;
                    }
                }
            }
        }
        System.out.println("Largest Subarrays Sum = " + largetSum);
        System.out.println("Smallest Subarrays Sum = " + smallesSum);
    }

    // Finding out maximum sum subarray using prefix array - O(n^2)
    public static void prefixsumSubarray(int arr[]) {
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;

        // prefix array
        int prefix[] = new int[arr.length];
        prefix[0] = arr[0];
        for (int i = 1; i < prefix.length; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                currSum = i == 0 ? prefix[j] : prefix[j] - prefix[i - 1];
                if (maxSum < currSum) {
                    maxSum = currSum;
                }
            }
        }
        System.out.println("Max sum = " + maxSum);
    }

    // Kadnes Algorithm - O(n)
    public static void kadnessumSubarray(int arr[]) {
        int cs = 0;
        int ms = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            cs = cs + arr[i];
            if (cs < 0) {
                cs = 0;
            }
            ms = Math.max(ms, cs);
        }
        System.out.println("Max sum = " + ms);
    }

    public static void main(String[] args) {
        int arr[] = { 2, 3, 4, 5, 6, 7, 8 };
        // printSubarrays(arr);
        // prefixsumSubarray(arr);
        kadnessumSubarray(arr);
    }
}
