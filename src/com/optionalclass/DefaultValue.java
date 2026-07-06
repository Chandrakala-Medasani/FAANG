package com.optionalclass;

//Use Optional to return a default value when a value is not present.

import java.util.Optional;

public class DefaultValue {

    public static void main(String[] args) {
        String str = null;
        Optional<String> op = Optional.ofNullable(str);
        if(op.isPresent())
            System.out.println(op.get());
        else
            System.out.println("Default value");
    }
}
