
package shapeassignment;

public class Cone extends Shape {

    // Stores the radius and height
    private double radius;
    private double height;

    // Constructor initializes radius and height
    public Cone(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    // Calculates the surface area
    @Override
    public double surface_area() {
        double slantHeight = Math.sqrt(
            (radius * radius) + (height * height)
        );

        return Math.PI * radius * (radius + slantHeight);
    }

    // Calculates the volume
    @Override
    public double volume() {
        return (Math.PI * radius * radius * height) / 3.0;
    }

    // Displays the cone information
    @Override
    public String toString() {
        return String.format(
            "Cone - Radius: %.2f, Height: %.2f, Surface Area: %.2f, Volume: %.2f",
            radius, height, surface_area(), volume()
        );
    }
}
