package basics;

public class Conditions {

    public static void main(String[] args) {

        switchCondition();
        ifElse();


        // Ternary Operator
        int a = 10;
        int b = 20;
        int max = (a > b) ? a : b;
        System.out.println("Maximum value is: " + max);

    }

    public static int ifElse() {

        int number = 10;

        // If-Else Condition
        if (number > 0) {
            System.out.println(number + " is a positive number.");
        } else if (number < 0) {
            System.out.println(number + " is a negative number.");
        } else {
            System.out.println("The number is zero.");
        }
        return 0;
    }

    public static void switchCondition() {

        // Switch Case Condition
        int day = 3;
        String dayName;

        switch (day) {
            case 1:
                dayName = "Monday";
                break;
            case 2:
                dayName = "Tuesday";
                break;
            case 3:
                dayName = "Wednesday";
                break;
            case 4:
                dayName = "Thursday";
                break;
            case 5:
                dayName = "Friday";
                break;
            case 6:
                dayName = "Saturday";
                break;
            case 7:
                dayName = "Sunday";
                break;
            default:
                dayName = "Invalid day";
                break;
        }

        System.out.println("Day " + day + " is " + dayName + ".");
    }

}
