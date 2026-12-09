package com.joysistvi.s07.activity;

import java.util.Scanner;

public class MultiplicationTableScanner_Activity {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ask the user which multiplication table they want to see
        System.out.print("Enter a number for the multiplication table: ");
        int number = scanner.nextInt();

        // Label the selected table
        System.out.println("==================================");
        System.out.println("Multiplication Table of " + number);
        System.out.println("==================================");

        // Loop multiplier from 1 through 10 and print <number> x <multiplier> = <product>
        for (int multiplier = 1; multiplier <= 10; multiplier++) {
            int product = number * multiplier;
            System.out.println(number + " x " + multiplier + " = " + product);
            System.out.println("==================================");
        }

        scanner.close();
    }
}