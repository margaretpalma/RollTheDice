package com.pluralsight;

public class Dice {
        //Math.random() generates a random decimal between 0.0 and 1.0
        //Math.random() * 6 - makes it 0.0 - 5.9...
        //int(Math.random() * 6 - integer 0-5
        //+1 increments

        public int roll() {
            int minValue = 1;
            int maxValue = 6;

            return (int)(Math.random() * maxValue) + minValue;
    }
}
