package com.joysistvi.s13.discussion;

public class Main {

    public static void main(String[] args) {
        //Ballpen ballpen = new Ballpen();
        Ballpen ballpen2 = new Ballpen("Pilot", "Black", 0.3, 15);
        Ballpen ballpen = new Ballpen("Pilot", "Blue", 0.5, 15);
        System.out.println(ballpen);
        System.out.println(ballpen2);


       /* ballpen.setBrand("HBW");
        System.out.println("Brand: " + ballpen.getBrand());
        ballpen.setColor("Black");
        System.out.println("Color: " + ballpen.getColor());
        ballpen.setPointSize(12);
        System.out.println("Point Size: " + ballpen.getPointSize());
        ballpen.setWeightInGrams(15);
        System.out.println("Weight in Grams: " + ballpen.getWeightInGrams());



        // *Ballpen Information Program
        /*
            Brand: Pilot
            Color: Black
            Point Size: 12
            Weight : 15 grams
         */

    }
}
