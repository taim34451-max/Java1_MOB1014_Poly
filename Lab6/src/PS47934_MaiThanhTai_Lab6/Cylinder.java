package com.poly.lab6;

public class Cylinder extends Circle {

    private double height;

    // Constructor
    public Cylinder(double radius, String color, double height) {
        super(radius, color);
        this.height = height;
    }

    // Getter & Setter
    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    // Tính thể tích
    public double getVolume() {
        return getArea() * height;
    }

    @Override
    public String toString() {
        return super.toString() +
               ", Height: " + height +
               ", Volume: " + getVolume();
    }
}