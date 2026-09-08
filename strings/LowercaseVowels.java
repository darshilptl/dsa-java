package strings;

import java.util.Scanner;

public class LowercaseVowels {

    // Count how many times lowercase vowles Occured in String enterd by the user
    public static int lowercasevowels(String str) {
        
        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == 'a' || str.charAt(i) == 'e' || str.charAt(i) == 'i' || str.charAt(i) == 'o'
                    || str.charAt(i) == 'u') {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string that you count lowercase vowles");
        String str = sc.nextLine();
        sc.close();
        System.out.println("The count of lowercase Vowels is " + lowercasevowels(str));
    }
}
