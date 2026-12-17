package com.joysistvi.s16.discussion;

// Parent / Super Class
public abstract class Animal {

    private String name;
    private int ageInMonths;

    public Animal(String name, int ageInMonths) {
        this.name = name;
        this.ageInMonths = ageInMonths;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAgeInMonths() {
        return ageInMonths;
    }

    public void setAgeInMonths(int ageInMonths) {
        this.ageInMonths = ageInMonths;
    }

    public abstract void eat();

    public abstract void makeSound();

    @Override
    public String toString() {
        return "Name: " + name + '\n' +
                "Age In Months: " + ageInMonths;
    }
}