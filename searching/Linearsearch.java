package searching;

public class Linearsearch {
    public static int linearSearch(int number[], int key) {

        for (int i = 0; i < number.length; i++) {
            if (number[i] == key) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {

        int[] nunber = { 2, 3, 4, 5, 6, 7, 8, 9 };
        int key = 6;

        int index = linearSearch(nunber, key);
        if (index == -1) {
            System.out.println("Key not found");
        } else {
            System.out.println("Key is at index" + index);
        }

    }

}
