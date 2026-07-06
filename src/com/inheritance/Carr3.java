package com.inheritance;

public class Carr3 extends Carr2{
//carr2 + carr3 = carr3
    //carr2 = carr+carr2
 public void test(){
     System.out.println("Welcome to Carr3 class");
 }

    public static void main(String[] args) {
        Carr3 c = new Carr3();
        c.start();
        c.display();
        c.test();
    }
}
