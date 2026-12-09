package com.joysistvi.s07.activity;

public class MultiplicationTablesNested_Activity {

    public static void main(String[] args) {
        // Outer loop controls which multiplication table is printed (1 through 10)
        for (int number = 1; number <= 10; number++) {
            System.out.println("Multiplication Table of " + number);

            // Inner loop runs multipliers 1 through 10 for the current outer 'number'
            for (int multiplier = 1; multiplier <= 10; multiplier++) {
                int product = number * multiplier;
                System.out.println(number + " x " + multiplier + " = " + product);
            }

            // Blank line between tables for readability
            System.out.println();
        }
    }
}