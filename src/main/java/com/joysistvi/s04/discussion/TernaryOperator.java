package com.joysistvi.s04.discussion;

public class TernaryOperator {

    public static void main(String[] args) {

        // Program that identifies the equivalent remarks of a grade

        int grade = 75;

        String remark = "";

        if (grade >= 90) { // 90 - 100
            remark = "A";
        } else if (grade > 80){ // 80 - 89
            remark = "B";
        } else if (grade >= 75) { // 75 - 79
            remark = "C";
        } else {
            remark = "F"; // 74 below
        }

        System.out.println("Remark: " + remark);
    }
}
