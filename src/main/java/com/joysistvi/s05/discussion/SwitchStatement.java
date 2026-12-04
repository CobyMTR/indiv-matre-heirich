package com.joysistvi.s05.discussion;

import java.util.Scanner;

public class SwitchStatement {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Day: ");
        int day = scanner.nextInt();

        String result = "";

        switch (day) {
            case 1:
                result = "Sunday";
                break;
            case 2:
                result = "Monday";
                break;
            case 3:
                result = "Tuesday";
                break;
            case 4:
                result = "Wednesday";
                break;
            case 5:
                result = "Thursday";
                break;
            case 6:
                result = "Friday";
                break;
            case 7:
                result = "Saturday";
                break;
            default:
                result = "Invalid Day";
                break;
        }

        System.out.println(" Day number : " + day);
        System.out.print(" Day name : " + result);
    }
}
