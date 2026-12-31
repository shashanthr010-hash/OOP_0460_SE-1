public class Triangle extends Shape {
    private final double base, height;

    public Triangle(double base, double height) {
        super("Triangle");
        this.base = base;
        this.height = height;
    }

    @Override
    public double area() {
        return 0.5 * base * height;
    }

    @Override
    public String toString() {
        return String.format("Triangle(b=%.2f, h=%.2f) -> area = %.2f", base, height, area());
    }
}
