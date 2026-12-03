package com.joysistvi.s04.activity;

public class TemporaryOperator {

    public static void main(String[] args) {
        // syntax ternary condition
        // (condition) ? true block : false block;

        // Find the Maximum of two numbers
        int num = 12, num2 = 24;

        int max = (num > num2) ? num : num2;
        System.out.println(max);


        int x = 10;

        // Identify 
        String result = (x > 0) ? "Positive" : "Negative";

        System.out.println(result + " Number");

    }
}
