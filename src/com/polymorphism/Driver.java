package com.polymorphism;

public class Driver {

    public static void main(String[] args) {

        Payment p =new Payment();
        p.processPayment();
        Payment p1 = new CreditCardPayment();
        p1.processPayment();
        Payment p2 = new UpiPayment();
        p2.processPayment();
        Payment p3 = new PayPalPayment();
        p3.processPayment();
    }
}
