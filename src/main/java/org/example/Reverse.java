//o(n) elementlarni teskari tartibda joylashtiradi, shu sababli barcha elementlar korib chiqishi kk
package org.example;

import java.util.ArrayList;
import java.util.Collections;

public class Reverse {
    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>();

        list.add("copybook");
        list.add("pan");
        list.add("pencil");

        Collections.reverse(list);
        System.out.println(list);
    }
}
