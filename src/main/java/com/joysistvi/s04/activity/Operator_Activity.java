package com.joysistvi.s04.activity;

public class Operator_Activity {

    public static void main(String[] args) {

        int age = 20;
        boolean hasValidID = true;
        boolean allowedToEnter = (age >= 18) && hasValidID;

        boolean isWeekend = false;
        boolean isHoliday = true;
        boolean noClassesToday = isWeekend || isHoliday;

        int score = 82;
        String examResult = (score >= 75) ? "Pass" : "Failed";

        int num = 45;
        int num2 = 30;
        int largerNumber = (num > num2) ? num : num2;

        System.out.println("=========================================");
        System.out.println("   LOGICAL & TERNARY OPERATORS ACTIVITY  ");
        System.out.println("=========================================");
        System.out.println("Allowed to enter event : " + allowedToEnter);
        System.out.println("No classes today       : " + noClassesToday);
        System.out.println("No classes today       : " + noClassesToday);
        System.out.println("Larger Number          : " + largerNumber);
        System.out.println("=========================================");
    }
}
