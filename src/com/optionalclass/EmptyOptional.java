package com.optionalclass;

//Write a program that returns an empty Optional when a null value is passed.

import java.util.Optional;

public class EmptyOptional {

    public static void main(String[] args) {
        String str = null;

        Optional<String> op = Optional.ofNullable(str);

            System.out.println(op);
    }
}
