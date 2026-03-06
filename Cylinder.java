/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Paintingshapes;

/**
 *
 * @author febianaafra
 */
public class Cylinder extends Shape {
    private double radius;  // Radius in feet
    private double height;  // Height in feet

    // Constructor: Sets up the cylinder.
    public Cylinder(double r, double h) {
        super("Cylinder");  // Call parent constructor
        radius = r;
        height = h;
    }

    // Returns the surface area of the cylinder.
    public double area() {
        return Math.PI * radius * radius * height;  // Lateral surface area as per instructions
    }

    // Returns the cylinder as a String.
    public String toString() {
        return super.toString() + " of radius " + radius + " and height " + height;
    }
}