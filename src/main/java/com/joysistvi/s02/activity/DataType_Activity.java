package com.joysistvi.s02.activity;

public class DataType_Activity {

    static void main(String[] args) {
        boolean isActive = true;
        char middleInitial = 'I';
        byte num = 100;
        short num2 = 200;
        int num3 = 10_000_000;
        long num4 = 10_000_0000000L;
        float price = 10.56789F;
        double price2 = 69.4958764957694;
        String firstName = "Heirich";
        String lastName = "Matre";

        // Expected Output: Matre, Heirich, I
        System.out.println(lastName + ", " + firstName + " " + middleInitial + '.');


        // concatenation(+) -> is the process of joining two or more strings together
    }

}
