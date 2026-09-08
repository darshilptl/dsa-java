package strings;

import java.util.Arrays;

public class Anagram {

    public static void main(String[] args) {
        String a = "cat";
        String b = "act";
        char ch1[] = a.toCharArray();
        char ch2[] = b.toCharArray();
        Arrays.sort(ch1);
        Arrays.sort(ch2);
        if (a.length() != b.length()) {
            System.out.println("Not Anagram");
        } else {
            if (Arrays.equals(ch1, ch2)) {
                System.out.println("Anagram");
            }
        }
    }
}
