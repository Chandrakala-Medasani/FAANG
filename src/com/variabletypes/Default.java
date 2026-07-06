package com.variabletypes;

public class Default {

    byte b;
   static short s;
    int i;
    long l;
    float f;
    double dd;
    char ch;
    boolean bb;
    String str;

    public static void main(String[] args) {
        Default d = new Default();
        System.out.println(d.b+90);
        System.out.println(Default.s);
        System.out.println(d.i);
        System.out.println(d.l);
        System.out.println(d.f);
        System.out.println(d.dd);
        System.out.println(d.ch);
        System.out.println(d.bb);
        System.out.println(d.str);

    }

}
