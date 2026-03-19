//o(1) but arraydagi elementlar indexi boylab joylashgan va unga togridan- togri kirish mm
package org.example;

import java.util.ArrayList;

public class Get {
    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>();

        list.add("malika");
        list.add("komola");
        list.add("madina");
        list.add("hojiakbar");

        System.out.println("elemant: " + list.get(1));
    }
}
