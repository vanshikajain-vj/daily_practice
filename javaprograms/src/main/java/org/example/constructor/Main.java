package org.example.constructor;
/*
Constructor:
A constructor is a special method:
Same name as class
No return type
Runs automatically when object is created
Used to initialize data
 */
/*
Use of constructor
Initialize object data
Ensure object is created in valid state
Inject dependencies (very important in Spring)
Restrict object creation (using private constructor)
 */
/*
We can declare constructor as private or public
Difference between private and public
Public:Object can be created from anywhere.Used in normal classes.
Private:Object CANNOT be created from outside the class.

Used in:
Singleton pattern
Utility classes
Factory methods
 */
class BankAccount{
    String accountHolderName;
    double balance;

    public BankAccount(String accountHolderName,double balance){
        this.accountHolderName=accountHolderName;
        this.balance=balance;
        System.out.println("Bank account created successfully");
    }

    void displayDetails(){
        System.out.println("Account Holder: " + accountHolderName+"Balance: " + balance);
    }
}

class DatabaseConnection {

    public DatabaseConnection() {
        System.out.println("Connection created");
    }
}

class PasswordUtil {

    // Private constructor
    private PasswordUtil() {
        throw new UnsupportedOperationException("Cannot create object");
    }

    public static boolean isValid(String password) {
        return password.length() >= 8;
    }
}



public class Main {
    static void main(String[] args) {
        BankAccount bankAccount= new BankAccount("Vanshika",50000);
        bankAccount.displayDetails();

        DatabaseConnection db = new DatabaseConnection();
        boolean valid = PasswordUtil.isValid("mypassword123");
        System.out.println("Final Result: " + valid);

    }

}

