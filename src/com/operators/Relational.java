package com.operators;

import java.util.Scanner;

public class Relational {

    public static void main(String[] args) {

        Scanner scr = new Scanner(System.in);
        System.out.println("Enter first number");
        int a = scr.nextInt();
        System.out.println("Enter second number");
        int b = scr.nextInt();

        System.out.println(a!=b);
    }
}
