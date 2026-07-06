package com.operators;

import java.util.Scanner;

public class Logical {

    public static void main(String[] args) {

        Scanner scr = new Scanner(System.in);
        int a = scr.nextInt();
        int b = scr.nextInt();
        int c = scr.nextInt();

        System.out.println((a>b)&&(a>c));
        System.out.println((a>b)||(a>c));

        boolean x = false;
        System.out.println(!x);
    }
}
