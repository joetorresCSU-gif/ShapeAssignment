
package shapeassignment;

public class Cylinder extends Shape {

    // Stores the radius and height
    private double radius;
    private double height;

    // Constructor initializes the radius and height
    public Cylinder(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    // Calculates the surface area
    @Override
    public double surface_area() {
        return 2 * Math.PI * radius * (radius + height);
    }

    // Calculates the volume
    @Override
    public double volume() {
        return Math.PI * radius * radius * height;
    }

    // Displays the cylinder information
    @Override
    public String toString() {
        return String.format(
            "Cylinder - Radius: %.2f, Height: %.2f, Surface Area: %.2f, Volume: %.2f",
            radius, height, surface_area(), volume()
        );
    }
}
