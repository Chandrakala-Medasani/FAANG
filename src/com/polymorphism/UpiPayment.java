package com.polymorphism;

public class UpiPayment extends Payment{

    @Override
    public void processPayment(){
        System.out.println("Payment is throught UPI");
    }
}
