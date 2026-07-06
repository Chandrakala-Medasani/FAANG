package com.operators;

import java.util.Scanner;

public class Arithmeti {

    public static void main(String[] args) {

        Scanner scr = new Scanner(System.in);
        System.out.println("Enter first number");
        int a = scr.nextInt();
        System.out.println("Enter second number");
        int b = scr.nextInt();

        System.out.println("Addition = " +(a+b));
        System.out.println("Subtraction = "+(a-b));
        System.out.println("Product = "+(a*b));
        System.out.println("Quotient = "+(a/b));
        System.out.println("Remainder = "+(a%b));
    }
}
