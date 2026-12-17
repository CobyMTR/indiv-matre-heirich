package com.joysistvi.s16.activity;

public abstract class Pen {
    private String brand;
    private String color;
    private double weightInGrams;

    public Pen() {
    }

    public Pen(String brand, String color, double weightInGrams) {
        this.brand = brand;
        this.color = color;
        this.weightInGrams = weightInGrams;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getWeightInGrams() {
        return weightInGrams;
    }

    public void setWeightInGrams(double weightInGrams) {
        this.weightInGrams = weightInGrams;
    }

    public abstract void write();
    {
        System.out.println("Writing with a pen.");
    }

    public void write(String text) {
        System.out.println("Writing \"" + text + "\" with a pen.");
    }

    public void write(String text, String inkColor) {
        System.out.println("Writing \"" + text + "\" in " + inkColor + " ink with a pen.");
    }

    public void refill() {
        System.out.println("Refilling the pen.");
    }

    public void store() {
        System.out.println("Storing the pen in the pencil case.");
    }

    public void prepareToWrite() {
        System.out.println("Preparing the pen to write.");
    }

    @Override
    public String toString() {
        return "Brand: " + brand +
                "\nColor: " + color +
                "\nWeight in Grams: " + weightInGrams;
    }
}