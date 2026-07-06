package com.variabletypes;
import java.util.Scanner;

public class ScannerMethods {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a value : ");
        long a = sc.nextLong();
        System.out.println("Enter b value : ");
        long b = sc.nextLong();
        long c = a+b;

        System.out.println("Addition = "+c);
    }
}
