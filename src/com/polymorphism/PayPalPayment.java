package com.polymorphism;

public class PayPalPayment extends Payment{

    @Override
    public void processPayment(){
        System.out.println("Payment is throught Pay Pal");
    }
}
