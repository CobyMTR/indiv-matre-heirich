package com.joysistvi.s05.discussion;

     import java.util.Scanner;

public class Nestedif {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Insert Grade :");

        int grade = scanner.nextInt();
        String remark = "";

        // Guard Clause / Early Exit
        if (grade < 0 || grade > 100) {
            System.out.println("Invalid Grade");
            return;
        }

        if (grade >= 90) {
            remark = "A";
        } else if (grade >= 80) {
            remark = "B";
        } else if (grade >= 75) {
            remark = "C";
        } else {
            remark = "F";
        }

        System.out.println("Remark: " + remark);


    }
}