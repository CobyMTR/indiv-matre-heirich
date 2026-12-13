package com.joysistvi.s14.activity;

public class Main {

    public static void main(String[] args) {
        Pen pen = new Pen("Panda", "Black", 20);
        Ballpen ballpen = new Ballpen("HBW", "Blue", 10, 20);
        Marker marker = new Marker("Pentel", "Black", 12, true);
        Pencil pencil = new Pencil("Mongol", "Orange", 7, "2B");

        System.out.println("=====================");
        System.out.println("       MY PEN:       ");
        System.out.println("=====================");
        System.out.println(pen);
        System.out.println("=====================");
        System.out.println(ballpen);
        System.out.println("=====================");
        System.out.println(marker);
        System.out.println("=====================");
        System.out.println(pencil);
        System.out.println("=====================");
    }

}
