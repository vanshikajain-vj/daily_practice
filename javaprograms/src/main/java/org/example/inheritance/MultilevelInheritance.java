package org.example.inheritance;
/*
A class inherits from a class which inherits from another class
 */

class Payment{
    void initiatePayment(){
        System.out.println("Initiating payment");
    }
}

class OnlinePayment extends Payment{
    void verifyOtp(){
        System.out.println("Verifying otp");
    }
}
class UpiPayment extends OnlinePayment{
    void scanQr(){
        System.out.println("Scanning Qr code");
    }
}
public class MultilevelInheritance {
    public static void main(String[] args) {
        //creating ob of lowest child
        UpiPayment upi = new UpiPayment();
        upi.initiatePayment();
        upi.verifyOtp();
        upi.scanQr();

    }
}
