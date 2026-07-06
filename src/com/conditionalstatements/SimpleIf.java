package com.conditionalstatements;

import java.util.Scanner;

public class SimpleIf {

    public static void main(String[] args){

        Scanner scr = new Scanner(System.in);
        System.out.println("Enter a number");
        int a = scr.nextInt();

        if(a%2 !=0){
            System.out.println("The given number is odd");
        }
    }
}
