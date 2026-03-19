package org.example;

import java.util.ArrayList;

public class AddForIndex {
    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>();

        list.add("phone");
        list.add("comp");
        list.add("tv");

        list.add(2,"air");

        System.out.println(list);
    }
}
