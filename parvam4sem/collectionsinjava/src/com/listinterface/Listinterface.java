package com.listinterface;

import java.util.ArrayList;
import java.util.List;

public class Listinterface {
    public static void main(String[] args) {

        List<Object> arr1 = new ArrayList<>();

        arr1.add(121);
        arr1.add("Hello");
        arr1.add(true);
        arr1.add('M');
        arr1.add(23.45);

        System.out.println(arr1);
    }
}