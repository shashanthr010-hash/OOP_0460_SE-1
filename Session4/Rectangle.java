public class Rectangle extends Shape {
    private final double length, width;

    public Rectangle(double length, double width) {
        super("Rectangle");
        this.length = length;
        this.width = width;
    }

    @Override
    public double area() {
        return length * width;
    }

    @Override
    public String toString() {
        return String.format("Rectangle(%.2f x %.2f) -> area = %.2f", length, width, area());
    }
}
