
package shapeassignment;

public class Sphere extends Shape {

    // Stores the radius of the sphere
    private double radius;

    // Constructor initializes the radius
    public Sphere(double radius) {
        this.radius = radius;
    }

    // Calculates the surface area
    @Override
    public double surface_area() {
        return 4 * Math.PI * radius * radius;
    }

    // Calculates the volume
    @Override
    public double volume() {
        return (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);
    }

    // Displays the sphere information
    @Override
    public String toString() {
        return String.format(
            "Sphere - Radius: %.2f, Surface Area: %.2f, Volume: %.2f",
            radius, surface_area(), volume()
        );
    }
}
