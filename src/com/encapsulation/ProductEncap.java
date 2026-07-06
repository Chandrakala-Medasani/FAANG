package com.encapsulation;

public class ProductEncap {

    public static void main(String[] args) {

        Product p = new Product(1,"Soap",45.55);
        System.out.println(p.getProductId());
        System.out.println(p.getProductName());
        System.out.println(p.getPrice());
    }
}
