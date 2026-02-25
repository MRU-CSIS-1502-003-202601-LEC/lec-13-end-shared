package main;

public class TutExampleThree {

    public static void main(String[] args) {

        StaticPlacings placingsOne = new StaticPlacings();
        StaticPlacings placingsTwo = new StaticPlacings();

        placingsOne.addBib("1234");
        System.out.println("Here's placingsOne: " + placingsOne);
        
        
        placingsTwo.addBib("9876");
        System.out.println("Here's placingsTwo: " + placingsTwo);
    }
}
