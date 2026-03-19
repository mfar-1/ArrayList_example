//o(n) but berlgan indexdagi elementni ochiradi kn barcha elementni 1 pozada siljitadi
package org.example;

import java.util.ArrayList;
import java.util.LinkedList;

public class Remove {
    public static void main(String[] args) {

        LinkedList<String> list = new LinkedList<>();

        list.add("one");
        list.add("two");
        list.add("three");
        list.add("four");

        list.remove(2);

        System.out.println(list);
    }
}
