
package shapeassignment;

public class ShapeArray {

    public static void main(String[] args) {

        // Create one object of each shape
        Sphere sphere = new Sphere(3.0);
        Cylinder cylinder = new Cylinder(4.0, 6.0);
        Cone cone = new Cone(4.0, 6.0);

        // Store all three objects in a Shape array
        Shape[] shapeArray = {sphere, cylinder, cone};

        // Display information for each shape
        for (Shape shape : shapeArray) {
            System.out.println(shape.toString());
        }
    }
}
