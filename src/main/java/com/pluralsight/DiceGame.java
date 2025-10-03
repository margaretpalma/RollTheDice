package com.pluralsight;

public class DiceGame {
    public static void main(String[] args) {

        //instance of Dice named Dice
        //integer variables for roll1, roll2
        //four different counters for 2, 4, 6, 7
        //call roll() method two times
        //roll1 = dice.roll()
        //roll2 = dice.roll();

        Dice dice = new Dice();
        //int roll1, roll

        int roll1, roll2;
        //2, 4, 6, 7

        int twoCount = 0;
        int fourCount = 0;
        int sixCount = 0;
        int sevenCount = 0;

        //loop dice

        for (int i = 1; i <= 100; i++) {
            roll1 = dice.roll();
            roll2 = dice.roll();

        //add rolls
        int sum = roll1 + roll2;
        //display rolls
            System.out.println("Roll " + i + ": " + roll1 + "-" + roll2 + " Sum: " + sum);


        }















        //print values
    }
}
