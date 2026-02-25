package main;

import java.util.ArrayList;

public class App {

    private final ArrayList<String> list;

    public App() {
        list = new ArrayList<>();
    }

    public void run() {
        // Will this blow up?
        list.add("Boomo?!?");
        System.out.println(list);
    }

}
