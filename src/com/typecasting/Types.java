package com.typecasting;

//primitive datatypes --> 8
// type casting --> converting one datatype to another datatype

//1. Implicit  2. Explicit

//Implicit --> small to big
//automatic
//no data loss

public class Types {

    public static void main(String[] args) {

        byte b = 127;
        int x = b;

        System.out.println("x = "+x);

        int v = 98765;
        long l = v;

        System.out.println("v = "+l);

    }
}
