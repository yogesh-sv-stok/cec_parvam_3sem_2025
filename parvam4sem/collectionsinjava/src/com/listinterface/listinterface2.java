package com.listinterface;

import java.util.ArrayList;
import java.util.List;

public class listinterface2 {
    public static void main(String[] args) {

        List<Integer> arr1 = new ArrayList<>();

        arr1.add(20);
        arr1.add(40);
        arr1.add(60);
        arr1.add(80);

        int ele = arr1.get(3);

        System.out.println(arr1);
        System.out.println(ele);
        
        arr1.forEach((value)->System.out.println(values));
        System.out.println(Collections.min(arr1));
        
    }
}