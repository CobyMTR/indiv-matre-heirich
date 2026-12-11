package com.joysistvi.s13.discussion;

public class Ballpen {

    // data hiding
    private String brand = "HBW";
    private String color = "Black";
    private double pointSize = 12;
    private double weightInGrams = 15;

    public Ballpen(String brand, String color, double pointSize, double weightInGrams) {
        this.brand = brand;
        this.color = color;
        this.pointSize = pointSize;
        this.weightInGrams = weightInGrams;
    }

    // default constructor
    public Ballpen() {

    }

    // setter/mutator method for brand
    public void setBrand(String brand) {
        this.brand = brand;
    }

    // getter/accessor method for brand
    public String getBrand() {
        return brand;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void setPointSize(double pointSize) {
        this.pointSize = pointSize;
    }

    public double getPointSize() {
        return pointSize;
    }

    public void setWeightInGrams(double weightInGrams) {
        this.weightInGrams = weightInGrams;
    }

    public double getWeightInGrams() {
        return weightInGrams;
    }

    // String Representation of an object
    @Override
    public String toString() {
        return "Brand: " + brand + "\n"
                + "Color: " + color + "\n"
                + "Point Size: " + pointSize + "\n"
                + "Weight in Grams: " + weightInGrams;
    }
}
