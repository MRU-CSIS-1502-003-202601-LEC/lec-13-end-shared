package main;

import java.util.ArrayList;

public class TutExampleOne {
    public static void main(String[] args) {

        ArrayList<String> letterList = new ArrayList<>();
        letterList.add("A");
        letterList.add("B");
        letterList.add("C");
        letterList.add("B");

        System.out.println();
        // System.out.println("==== using contains and indexOf with ArrayList<String>
        // ====");

        // System.out.printf("%s contains \"C\" is: %b%n", letterList,
        // letterList.contains("C"));
        // System.out.printf("%s contains \"F\" is: %b%n", letterList,
        // letterList.contains("F"));
        // System.out.println();
        // System.out.printf("The index of \"B\" in %s is: %d%n", letterList,
        // letterList.indexOf("B"));
        // System.out.printf("The index of \"X\" in %s is: %d%n", letterList,
        // letterList.indexOf("X"));

        // System.out.println();
        System.out.println("==== using contains and indexOf with ArrayList<Cat> ====");

        ArrayList<Cat> catList = new ArrayList<>();
        catList.add(new Cat("Shizu", 23));
        catList.add(new Cat("Parker", 9));
        catList.add(new Cat("Tribble", 10));
        catList.add(new Cat("Minou", 16));

        System.out.printf("%s contains \"C\" is: %b%n", catList, catList.contains(new
        Cat("Shizu", 23)));
        System.out.printf("%s contains \"F\" is: %b%n", catList, catList.contains(new
        Cat("Sanchez", 18)));
        System.out.println();
        System.out.printf("The index of \"B\" in %s is: %d%n", catList,
        catList.indexOf(new Cat("Parker", 9)));
        System.out.printf("The index of \"X\" in %s is: %d%n", catList,
        catList.indexOf(new Cat("Skittles", 9)));

    }
}