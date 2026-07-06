package com.optionalclass;

//Use Optional with ifPresent() to print a value if it’s present.

import java.util.Optional;

public class IfPresent {

    public static void main(String[] args) {

        String str = "faang";
        Optional<String> op = Optional.ofNullable(str);
        op.ifPresent(System.out::println);
    }
}
