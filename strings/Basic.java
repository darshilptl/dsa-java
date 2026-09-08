package strings;

import java.util.*;

public class Basic {
 
    
    public static void main(String[] args) {

        // Strings are Immutable

        // String Declaration
        String str = "Darshil";
        String str1 = new String("Patel");

        // String Concatenation
        String str2 = str + str1 ;
        System.out.println(str2);

        // Inputs in the String
        Scanner sc = new Scanner(System.in);
        String str3;
        str3 = sc.nextLine();
        System.out.println(str3);
        sc.close();

        // charAt Function
        CharPrint(args);
        
    }

    // charAt function
    public static void CharPrint(String[] args) {
        String str4 = "Darshil Patel";
        for (int i = 0; i<str4.length(); i++){
            System.out.print(str4.charAt(i));
        }
    }
}
