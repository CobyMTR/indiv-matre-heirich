package com.joysistvi.s10.discussion;

import java.util.Scanner;

public class LoginProgram {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String registeredEmail = "sj5.hmatre26@joysistvi.edu.ph";
        String registeredPassword = "cobypogi123";

        int maxAttempts = 3;
        boolean isLoggedIn = false;

        System.out.println("======== LOGIN ========");

        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            System.out.print("Enter email: ");
            String email = scanner.nextLine();
            System.out.print("Enter password: ");
            String password = scanner.nextLine();

            if (email.equals(registeredEmail) && password.equals(registeredPassword)) {
                System.out.println("Login successful. Welcome to CodeGo");
                isLoggedIn = true;
                break; // stop the loop, no more attempts needed
            } else {
                System.out.println("Invalid email or password.");

                // show the attempts left only if there are any
                int remaining = maxAttempts - attempt;

                if (remaining <= 2) {
                    System.out.println("\nAttempts left: " + remaining);
                }
            }
        }

        if (!isLoggedIn) {
            System.out.println("Too many failed attempts. Account locked.");
        }

        scanner.close();
    }
}