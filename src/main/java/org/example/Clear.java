//o(n) har bir elementni olib tashlashi kk
package org.example;

import java.util.ArrayList;

public class Clear {
    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>();

        list.add("blue");
        list.add("white");
        list.add("green");
        list.add("black");

        System.out.println("list: " + list);

        list.clear();
        System.out.println("list tozalangandan ken: " + list);
    }
}
