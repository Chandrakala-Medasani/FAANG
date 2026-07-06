package com.operators;

import java.util.Scanner;

public class Increment {

    public static void main(String[] args) {

       Scanner scr = new Scanner(System.in);
//       int x = scr.nextInt();

       double d1 = scr.nextDouble();
       double d2 = scr.nextDouble();
       double d3 = d1+d2;

        System.out.println(d3);


//        int y = ++x + x++ + ++x; // 9 + 9 + 11
//
//        System.out.println(y);
    }
}
