package basics;

public class Operators {

    public static void main(String[] args) {

        unaryOperators();
        binaryOperators();
        relationalOperators();
        logicalOperators();

        // Assignment Operators
        int x = 5;
        x += 10; // similar as x = x+10;
        x -= 10; // similar as x = x-10;
        x *= 10; // similar as x = x*10;
        x /= 10; // similar as x = x/10;
        System.out.println(x);

    }

    public static void unaryOperators() {

        // Unary operators - Arithmetic

        /*
         * pre increment unary operators
         * ++a - first value change
         * 1) value change
         * 2) value use
         */
        int c = 5;
        int d = ++c;
        System.out.println(c);
        System.out.println(d);

        /*
         * post increment unary operators
         * a++
         * 1) value use
         * 2) value change
         */
        int e = 10;
        int f = e++;
        System.out.println(e);
        System.out.println(f);

    }

    public static void binaryOperators() {

        // Binary Operators - Arithmetic

        int a = 10;
        int b = 5;

        // Arithmetic Operators
        System.out.println("a + b = " + (a + b)); // Addition
        System.out.println("a - b = " + (a - b)); // Subtraction
        System.out.println("a * b = " + (a * b)); // Multiplication
        System.out.println("a / b = " + (a / b)); // Division
        System.out.println("a % b = " + (a % b)); // Modulus

    }

    public static void relationalOperators() {

        int a = 10;
        int b = 5;

        // Relational Operators
        System.out.println("\nRelational Operators:");
        System.out.println("Equal to: " + (a == b)); // false
        System.out.println("Not equal to: " + (a != b)); // true
        System.out.println("Greater than: " + (a > b)); // true
        System.out.println("Less than: " + (a < b)); // false
        System.out.println("Greater than or equal to: " + (a >= b)); // true
        System.out.println("Less than or equal to: " + (a <= b)); // false

    }

    public static void logicalOperators() {

        // Logical Operators
        boolean y = true;
        boolean z = false;
        System.out.println("\nLogical Operators:");
        System.out.println("Logical AND: " + (y && z)); // false
        System.out.println("Logical OR: " + (y || z)); // true
        System.out.println("Logical NOT: " + (!y)); // false

    }

}
