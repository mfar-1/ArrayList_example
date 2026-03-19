//o(1) u elementlar sonini oladi barcha elementlarni korb chiqishishrtmas
package org.example;

import java.util.ArrayList;

public class Size {
    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>();

        list.add("a");
        list.add("b");
        list.add("c");
        list.add("d");

        System.out.println(list.size() + "ta elemant bor");
    }
}
