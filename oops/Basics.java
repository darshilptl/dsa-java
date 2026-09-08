package oops;

public class Basics {

    public static void main(String[] args) {

        // Basic Object creation
        Pen p1 = new Pen(); // Creates a pen called p1
        p1.setColor("White");
        p1.color = "Yellow";
        p1.setTip(5);
        p1.tip = 5;

        // Access Modifiers
        BankAccount myAcc = new BankAccount();
        myAcc.username = "Darshil";
        myAcc.setPassword("D@r$hil01");
        // System.out.println(myAcc.getPassword());
    }

}

class Pen {
    String color;
    int tip;

    void setColor(String newColor) {
        color = newColor;
    }

    void setTip(int Tip) {
        this.tip = Tip;
    }
}

// ACCESS MODIFIERS or ACCESS SPECIFIERS

class BankAccount {
    public String username;
    private String password;

    // Get : to return the value
    // Set : to modify the value
    // this : this keyword is used to refer to the current object
    String getPassword() {
        return this.password;
    }

    void setPassword(String pwd) {
        password = pwd;
    }

}