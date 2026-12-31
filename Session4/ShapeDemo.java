// CS25407406 - Practical Session No. 4
// Runtime polymorphism: one Shape[] array, dynamic dispatch of
// area() and toString() decides the behaviour at run time.

public class ShapeDemo {
    public static void main(String[] args) {
        Shape[] shapes = {
            new Circle(3.0),
            new Rectangle(4.0, 5.0),
            new Triangle(6.0, 8.0)
        };

        double total = 0;
        // The compiler only knows "Shape"; the JVM picks the real
        // subclass method at run time (dynamic method dispatch).
        for (Shape s : shapes) {
            System.out.println(s);          // overridden toString()
            total += s.area();              // overridden area()
        }
        System.out.printf("%nTotal area of all shapes = %.2f%n", total);

        // Largest shape found polymorphically
        Shape largest = shapes[0];
        for (Shape s : shapes) {
            if (s.area() > largest.area()) largest = s;
        }
        System.out.println("Largest shape: " + largest);
    }
}
