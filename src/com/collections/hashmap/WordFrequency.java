package com.collections.hashmap;

import java.util.HashMap;
import java.util.Map;

public class WordFrequency {

    public static void main(String[] args) {

        String str = "Java is a popular language Java";

        HashMap<String,Integer> hm = new HashMap<>();

        for(String s : str.split(" ")){
            hm.put(s, hm.getOrDefault(s,0)+1);
        }

        for(Map.Entry<String,Integer> entry : hm.entrySet()){
            if(entry.getValue()>1)
                System.out.println(entry.getKey());
        }

    }
}   