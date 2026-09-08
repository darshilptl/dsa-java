package strings;

public class LargestString {
    
    // Function to find the largest string among the three strings
    
    public static String largestString(String str1, String str2, String str3) {
        String largest = " ";
        if (str1.length() > str2.length() && str1.length() > str3.length()){
            largest = str1;
        }
        else if (str2.length() > str1.length() && str2.length() > str3.length()){
            largest = str2;
        }
        else{
            largest = str3;
        }
        return largest;

    }

    public static void main(String[] args) {

        String str1 = "Darshil Patel";
        String str2 = "Swaminarayan Bhagwan";
        String str3 = "Ghanashyam Maharaj";

        System.out.println(largestString(str1, str2, str3));

    }
}
