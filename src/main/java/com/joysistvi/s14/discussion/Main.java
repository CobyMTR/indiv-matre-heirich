package com.joysistvi.s14.discussion;

public class Main {

    public static void main(String[] args) {
        Animal animal = new Animal("Ryder", 20);
        animal.eat();
        animal.makeSound();

        Cat cat = new Cat("Coby2", 9, "Orange");

        System.out.println("=== Cat ===");
        System.out.println(cat);
        cat.eat();
        cat.makeSound();
        cat.scratch();
        cat.setFurColor("Orange");
        System.out.println("Color: " + cat.getFurColor() + ".");

        System.out.println("");
    }   
}