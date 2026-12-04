package com.joysistvi.s05.discussion;

public class ifStatementJava {
    public static void main(String[] args) {

        // simple if

        int num = 50, num2 = 24;
        int x = 0;
        if (num > num2) {
            x = num;
        } else {
            x = num2;
        }

        System.out.println(x);

        String result = "";
        if (x < 0) {
            result = "Negative";
        } else {
            result = "Positive";
        }

        System.out.println(result);
    }
}
