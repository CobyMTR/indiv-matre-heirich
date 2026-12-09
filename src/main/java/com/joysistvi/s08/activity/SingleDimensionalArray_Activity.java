package com.joysistvi.s08.activity;

import java.util.Scanner;

public class SingleDimensionalArray_Activity {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Declare a single-dimensional int array for 5 numbers
        int[] numbers = new int[5];

        // 2. Ask for five numbers and store each in the array
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }

        // 3. Display the entered numbers in order
        System.out.print("\nNumbers entered: ");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i]);
            if (i < numbers.length - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();

        // 4 & 5. Compute sum, average, highest, and lowest
        int sum = 0;
        int highest = numbers[0];
        int lowest = numbers[0];

        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];

            if (numbers[i] > highest) {
                highest = numbers[i];
            }
            if (numbers[i] < lowest) {
                lowest = numbers[i];
            }
        }

        // Cast sum to double so decimal averages (like 12.5) are not truncated
        double average = (double) sum / numbers.length;

        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);
        System.out.println("Highest number: " + highest);
        System.out.println("Lowest number: " + lowest);

        scanner.close();
    }
}