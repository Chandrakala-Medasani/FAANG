package com.collections.hashmap;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class CharacterCount {

    public static void main(String[] args) {

        String str = "chandrakala";

        LinkedHashMap<Character,Integer> hm = new LinkedHashMap<>();

        for(Character ch : str.toCharArray()){
            hm.put(ch, hm.getOrDefault(ch,0)+1);
        }

        for(Map.Entry<Character,Integer> entry : hm.entrySet()){
            System.out.println(entry.getKey()+" = "+entry.getValue());
        }


    }
}
