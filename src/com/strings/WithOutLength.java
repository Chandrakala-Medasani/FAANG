package com.strings;

public class WithOutLength {

    public static void main(String[] args) {

        String str = "Chandu";
//        char[] ch = str.toCharArray();
//        System.out.println(ch.length);
        int count = 0;
        for(char ch : str.toCharArray()){
            count++;
        }
        System.out.println(count);
    }
}
