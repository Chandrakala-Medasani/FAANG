package com.optionalclass;

//Use Optional to prevent a NullPointerException while accessing a potentially null value

import java.util.Optional;

public class PreventNullPointer {

    public static void main(String[] args) {

        String str=null;
        Optional<String> op = Optional.ofNullable(str);
        if(op.isPresent())
            System.out.println(op.get());
    }
}
