/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Paintingshapes;

/**
 *
 * @author febianaafra
 */
public abstract class Shape {
    private String shapeName;  // Instance variable for the name of the shape

    // Constructor: Sets up the shape with a name.
    public Shape(String name) {
        shapeName = name;
    }

    // Abstract method: Must be implemented by subclasses to compute the area.
    public abstract double area();

    // toString method: Returns the name of the shape.
    public String toString() {
        return shapeName;
    }
}