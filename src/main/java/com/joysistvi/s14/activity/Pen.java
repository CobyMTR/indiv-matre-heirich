package com.joysistvi.s14.activity;

public class Pen {

    private String brand = "Panda";
    private String color = "Black";
    private double weightInGrams = 20;

    public Pen(String brand, String color, double weightInGrams) {
        this.brand = brand;
        this.color = color;
        this.weightInGrams = weightInGrams;
    }

    public String getBrand() {
        return brand;
    }

    public String getColor() {
        return color;
    }

    public double getWeightInGrams() {
        return weightInGrams;
    }

    public void write() {
        System.out.println("Writing with a pen.");
    }

    @Override
    public String toString() {
        return "Type: Pen\n" +
                "Brand: " + brand + "\n" +
                "Color: " + color + "\n" +
                "Weight In Grams: " + weightInGrams + "\n";
    }
}
