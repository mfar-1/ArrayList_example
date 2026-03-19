//o(n) but yangi arr yaratadi va barcha eskilarni yangiga copy qiladi.
//add()
package org.example;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();

        list.add("apple");
        list.add("banana");
        list.add("orange");
        list.add("kiwi");
        list.add("grapes");
        list.add("peach");

        System.out.println(list);
    }
}