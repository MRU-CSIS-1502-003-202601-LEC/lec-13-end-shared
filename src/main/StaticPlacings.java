package main;

import java.util.ArrayList;

public class StaticPlacings {

    private ArrayList<String> bibNums;

    public StaticPlacings() {
        bibNums = new ArrayList<>();
    }

    public void addBib(String bib) {
        bibNums.add(bib);
    }

    public String toString() {
        return bibNums.toString();
    }

}
