package com.joysistvi.s05.activity;

public class AgeCategorizer_Activity {

    public static void main(String[] args) {
        // 1. Declare and initialize variable
        int age = 24;

        // Header matching sample output
        System.out.println("=========================================");
        System.out.println("        AGE CATEGORIZER ACTIVITY         ");
        System.out.println("=========================================");

        // 2. Validate the age (0 to 100 inclusive)
        if (age < 0 || age > 100) {
            System.out.println("Invalid Age");
            System.out.println("=========================================");
            return; // Terminate program immediately
        }

        // 3. Categorize age using an if-else-if ladder
        String category;
        if (age <= 2) {
            category = "Baby";
        } else if (age <= 12) {
            category = "Child";
        } else if (age <= 19) {
            category = "Teenager";
        } else if (age <= 29) {
            category = "Young Adult";
        } else if (age <= 59) {
            category = "Adult";
        } else {
            category = "Senior";
        }

        // 4. Display the output
        System.out.println("Age      : " + age);
        System.out.println("Category : " + category);
        System.out.println("=========================================");
    }
}