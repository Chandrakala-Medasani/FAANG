package com.inheritance;

public class Carr2 extends Carr{

    public void display(){
        System.out.println("Welcome to Child class");
    }

    public static void main(String[] args) {
        Carr2 c = new Carr2();
        c.start();
        c.display();
    }
}
