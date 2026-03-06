/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Paintingshapes;

/**
 *
 * @author febianaafra
 */
public class Rectangle extends Shape {
    private double length;  // Length in feet
    private double width;   // Width in feet

    // Constructor: Sets up the rectangle.
    public Rectangle(double l, double w) {
        super("Rectangle");  // Call parent constructor
        length = l;
        width = w;
    }

    // Returns the surface area of the rectangle.
    public double area() {
        return length * width;
    }

    // Returns the rectangle as a String.
    public String toString() {
        return super.toString() + " of length " + length + " and width " + width;
    }
}
