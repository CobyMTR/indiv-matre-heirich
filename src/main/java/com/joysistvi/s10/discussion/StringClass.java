package com.joysistvi.s10.discussion;

import java.util.Locale;
import java.util.Scanner;

public class StringClass {


    // Program that identifies the access level of a role yped by the user
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter role (ADMIN/TRAINER/TRAINEE): ");
        String role = scanner.nextLine().trim();

        // toUpperCase() converts the input to ALL CAPS first

        String access;
        if (role.equalsIgnoreCase("ADMIN")) {
            access = "Full access: manage users and activity";
        } else if (role.equalsIgnoreCase("TRAINER")) {
            access = "Can record activities";
        } else if (role.equalsIgnoreCase("TRAINEE")) {
            access = "Can view own submitted activity and check result";
        } else {
            access = "No access. Login first.";
        }
        System.out.println(access);

        access = switch (role.toUpperCase()) {
            case "ADMIN" -> "Full access: manage users and activity";
            case "TRAINER" -> "Can record activities";
            case "TRAINEE" -> "Can view own submitted activity and check result";
            default -> "No access";

        // toUpperCase() converts the input to ALL CAPS first

        // String access = switch (role.toUpperCase()) {
        //    case "ADMIN" ->  "Full Access: manage users and activity";
        //   case "TRAINER" ->  "Can record activities";
        // case "TRAINEE" ->  "Can view own submit activity and check result";
        //   default -> "No access";

        };


    }
}
