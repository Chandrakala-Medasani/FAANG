package com.java8.functionalinterface;

import com.encapsulation.StudentClass;

public class PrinterLambda {

    public static void main(String[] args) {

        StudentClass s = new StudentClass();
        s.setRollNo(-1);
        s.setName("Chandu");
        s.setMarks(99);
        System.out.println(s.getRollNo()+" "+s.getName()+" "+s.getMarks());


//
//            Printer p = (msg) -> System.out.println("Hello, Java!"+msg);
//            p.print("hi");

//        String str = "chandra kala";
//        System.out.println(str.replace('a','@'));
    }
}
