package com.engineeringdigest.collectionframework.functionalprogramming;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class HigherOrderFunctions {

    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("Apple");
        list.add("Orange");
        list.add("Grapes");
        list.add("Banana");
        list.add("Kiwi");
        list.sort(String::compareTo); // using comparator with method reference
        System.out.println(list);
        Comparator<String> comparator = (String::compareTo);
        Comparator<String> comparatorReversed = comparator.reversed();
        list.sort(comparatorReversed);
        System.out.println(list);
    }
}
