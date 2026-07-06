package com.variabletypes;

public class Local {

    static public void display(){
        int i= 90;
        int x = 109;
        System.out.println(i);
        System.out.println(x);
    }

    public static void main(String[] args) {
        int x ;
        display(); // 90 109
        x=94;
        System.out.println(x+10); // 104

    }
}
