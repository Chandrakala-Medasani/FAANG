package com.optionalclass;

//Demonstrate how to use Optional.ofNullable() with null checks.

import java.util.Optional;

public class NullChecks {

    public static void main(String[] args) {

        String str = null;
        Optional<String> op = Optional.ofNullable(str);
        if(op.isPresent())
            System.out.println(op.get().length());
        else
            System.out.println("The String is empty");
    }

}
