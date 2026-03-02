package org.example.abstraction;
/*
Abstraction means hiding the implementation details and exposing only the required behavior
Example:We click on pay but don't know how bank server,encryption,DB updates work
We only see the action not the internal logic..that's abstraction
 */

/*
Interface defines what a class must do,defines only the contract
methods are abstract by default and supports multiple inheritance
on;y method declaration
no constructors
no instance variables
used for full abstraction

Abstract Class can have both abstract+concrete methods
Used when class share common behavior
provides common code+forces implementation
 */
/*
Why interfaces achieve 100% abstarction?
Before Java 8,
Interface methods were only abstract
no method body allowed,only method declaration
So,it defined only what to do not how to do,implementation decides how
 */
//Abstract class
abstract class BankPayment{
    protected String bankName;

    public BankPayment(String bankName){
        this.bankName=bankName;
    }
    //concrete method
    public void printReceipt(){
        System.out.println("Transaction completed from"+ bankName);
    }
    //abstract method
    public abstract void pay(double amount);
}
//child class
class ICICBank extends BankPayment{
    public ICICBank(String bankName) {
        super(bankName);
    }

    @Override
    public void pay(double amount) {
        System.out.println("Paying "+amount+"using "+bankName);
    }
}

//interface
interface Payment{
    void pay(double amount);
}
class Upi implements Payment{
    public void pay(double amount){
        System.out.println("Paying "+amount+"using Upi");
    }
}
public class AbstractClass {
    static void main() {
        ICICBank payment= new ICICBank("ICIC Bank");
//        payment.printReceipt();
//        payment.pay(3000.0);
        Upi upiPayment= new Upi();
        upiPayment.pay(50000);
    }
}

/*
Diamond problem:If class C inherits from class A and class B
and both A and B inherit from the same parent
Then C gets duplicate implementation leading to ambiguity
Java avoids this by not allowing multiple inheritance with classes
Interfaces solve this problem  as they don't provide implementation,class must override method So java knows exactly which implementation to use
 */


