package org.example.polymorphism;
/*
Polymorphism means “one thing, many forms.
The same method name behaves differently depending on the situation.
Example (Payment System)
Imagine a Payment system:
On clicking “Pay”
But payment can happen via:
Credit Card
UPI
Net Banking
Same action → pay()
Different behavior → based on payment type
That’s polymorphism.
 */
/*
Conpile time polymorphism
Decided at compile time happens when:
same method name,diff parameters(number/type/order)
decision made at compile time
 */
/*
Run time Polymorphism deceide at runtime it happens when:
Child class provides its own implementation
Same method signature
Uses inheritance
 */
class PaymentService{
    void pay(int maount){
        System.out.println("Paid+ amount");
    }
    void pay(int amount, String cardNumber) {
        System.out.println("Paid using Card");
        System.out.println("Amount: ₹" + amount);
        System.out.println("Card Number: " + maskCard(cardNumber));
    }
    void pay(int amount, String upiId, String bank) {
        System.out.println("Paid using UPI");
        System.out.println("Amount: ₹" + amount);
        System.out.println("UPI ID: " + upiId);
        System.out.println("Bank: " + bank);
    }

    // Helper method to mask card number
    private String maskCard(String cardNumber) {
        return "XXXX-XXXX-XXXX-" + cardNumber.substring(cardNumber.length() - 4);
    }
}

class Vehicle {
    void start() {
        System.out.println("Vehicle starting...");
    }
}

class Car extends Vehicle {
    @Override
    void start() {
        System.out.println("Car starts with key ignition");
    }
}

class ElectricCar extends Vehicle {
    @Override
    void start() {
        System.out.println("Electric car starts with button");
    }
}
public class PolymorphismClass {
    static void main() {
//        PaymentService payment = new PaymentService();
//
//        payment.pay(500);
//        payment.pay(2000, "1234567812345678");
//        payment.pay(1500, "vanshika@upi", "ICICI");
        Vehicle v1= new Car();
        Vehicle v2= new ElectricCar();
        v1.start();
        v2.start();


    }
}
