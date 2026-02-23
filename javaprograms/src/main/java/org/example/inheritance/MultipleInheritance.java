package org.example.inheritance;

interface BankPayment {
    void pay();
}

interface RewardSystem {
    void applyReward();
}

class CreditCards implements BankPayment, RewardSystem {

    public void pay() {
        System.out.println("processing credit card payment");
    }

    public void applyReward() {
        System.out.println("applying reward points");
    }
}

public class MultipleInheritance {
    public static void main(String[] args) {

        CreditCards creditCard = new CreditCards();  // ✅ changed here
        creditCard.pay();
        creditCard.applyReward();
    }
}