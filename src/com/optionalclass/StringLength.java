package com.optionalclass;

//Write a program using Optional that calculates the length of a string only if it’s not null.

import java.util.Optional;

public class StringLength {

    public static void main(String[] args) {

        String str= null;

        Optional<String> op = Optional.ofNullable(str);
        if(op.isPresent())
            System.out.println(op.get().length());
    }
}
