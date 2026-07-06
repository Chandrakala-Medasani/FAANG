package com.encapsulation;

public class Driver {

    public static void main(String[] args) {

        Employee e = new Employee();
        e.setENo(1);
        e.setEname("Senthil");
        e.setElocation("Texas");
        System.out.println(e.getENo()+" "+e.getEname()+" "+e.getElocation());
    }
}
