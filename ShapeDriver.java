public class ShapeDriver {
    public static void main(String[] args) {
        try {
            // Polymorphism: Storing subclasses in a Shape reference
            Shape s1 = new Circle(5.0);
            Shape s2 = new Rectangle(4.0, 6.0);
            Shape s3 = new Triangle(3.0, 4.0, 5.0);

            System.out.println("Circle Area: " + s1.getArea());
            
            // Testing Exception Handling:
            Shape s4 = new Triangle(1.0, 1.0, 10.0); // This will trigger the exception

        } catch (InvalidShapeException e) {
            System.out.println("Error creating shape: " + e.getMessage());
        }
    }
}