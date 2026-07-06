package com.polymorphism;

public class CreditCardPayment extends Payment{

    @Override
    public void processPayment(){
        System.out.println("Payment is throught Credit card");
    }
}
