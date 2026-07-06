package com.conditionalstatements;

import java.util.Scanner;

public class NestedIf {

    public static void main(String[] args) {

        Scanner scr = new Scanner(System.in);
        System.out.println("Enter the gender");
        char ch = scr.next().charAt(0);
        System.out.println("Enter the age");
        int age = scr.nextInt();

        if(ch=='m'){
            if(age>18){
                System.out.println("Man");
            }
            else {
                System.out.println("Boy");
            }
        }
        else if(ch=='f'){
            if(age>18){
                System.out.println("WoMan");
            }
            else {
                System.out.println("girl");
            }
        }
        else{
            System.out.println("Please enter the correct gender");
        }
    }
}
