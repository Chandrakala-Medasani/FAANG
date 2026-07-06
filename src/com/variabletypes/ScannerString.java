package com.variabletypes;

import java.util.Scanner;

public class ScannerString {

    public static void main(String[] args) {

        Scanner scr = new Scanner(System.in);
        String str = scr.nextLine();
        System.out.println(str);
        char ch = scr.next().charAt(0);
        System.out.println(ch);

    }
}
