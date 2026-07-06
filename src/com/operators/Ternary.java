package com.operators;

import java.util.Scanner;

public class Ternary {

    public static void main(String[] args) {

        Scanner scr = new Scanner(System.in);
        System.out.println("Enter the age");
        int age = scr.nextInt();

        String str = (age<=18)?"Not Eligible to vote":" eligible to vote";
        System.out.println(str);
    }
}
