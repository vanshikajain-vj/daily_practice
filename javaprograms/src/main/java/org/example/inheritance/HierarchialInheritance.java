package org.example.inheritance;
/*
Multiple child classes inherit from one parent
 */
class PaymentWay{
    void processPayment(double amount){
        System.out.println("Processing generic payment of :+amount");
    }
}

class NetBanking extends PaymentWay{
    @Override
    void processPayment(double amount) {
        System.out.println("Processing net banking payment of "+amount);
    }
}

class DebitCard extends PaymentWay{
    @Override
    void processPayment(double amount) {
        System.out.println("Processing debit card payment of "+amount);
    }
}

public class HierarchialInheritance {
    public static void main(String[] args) {
        NetBanking netBanking= new NetBanking();
        DebitCard debitCard= new DebitCard();
        netBanking.processPayment(25000);
        debitCard.processPayment(130000);
    }
}
/*
Multiple Inheritance is not supported with classes in java
Diamond problem:if both parent classes have same method,ambiguity occurs which method should execute
Java supports multiple inheritance using interfaces

 */

