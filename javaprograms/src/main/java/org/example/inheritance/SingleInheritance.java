package org.example.inheritance;
/*

Inheritance is an object oriented programming concept where once class acquires the properties and behavior of another class using extends.
It promotes:
Code reusability
Method Overriding(runtime polymorphism)
better structure
Types of Inheritance:
1.Single Inheritance: when a child class inherits from a parent class
Prob with inheritance is tight coupling,if parent changes child may break.Thats why composition is preferred in real prob:has a relationship
 violates SRP
 */


class PaymentGateway{
    void processPayment(double amount){
        System.out.println("Processing amount: "+amount);
    }
}

class CreditCard extends PaymentGateway{
    void validateCard(){
        System.out.println("validating card details");
    }
}


public class SingleInheritance {
    public static void main(String[] args) {
        CreditCard payment= new CreditCard();
        payment.processPayment(5000);
        payment.validateCard();

    }
}
/*
Composition is preffered in real projects
problem
 */