package com.optionalclass;

//Write a program that demonstrates the orElse() method to provide a default value if the Optional is empty.

import java.util.Optional;

public class OrElse {

    public static void main(String[] args) {

        String str = null;

        Optional<String> op = Optional.ofNullable(str);
        System.out.println(op.orElse("Default value"));
    }
}
