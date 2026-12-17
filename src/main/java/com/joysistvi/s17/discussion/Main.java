package com.joysistvi.s17.discussion;

public class Main {

    public static void main(String[] args) {
        int role = 3;

        if (role == 1) {
            System.out.println(Role.TRAINEE);
        } else if (role == 2) {
            System.out.println(Role.ADMIN);
        } else if (role == 3) {
            System.out.println(Role.TRAINER);
        } else {
            System.out.println("Invalid Credential.");
        }
    }
}