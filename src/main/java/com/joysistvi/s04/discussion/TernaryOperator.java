package com.joysistvi.s04.discussion;

public class TernaryOperator {

    public static void main(String[] args) {

        // Program that identifies grades equivalent letter

        int grade = 90;

        String remark = "";

        if (grade >= 90) { // 90 - 100
            remark = "A";
        } else if (grade >= 80){ // 80-89
            remark = "B";
        } else if (grade >= 75) { // 70 - 79
            remark = "C";
            
        } else {
            remark = "F"; // 74 below
        }

        System.out.println("Remark: " + remark);
    }
}
