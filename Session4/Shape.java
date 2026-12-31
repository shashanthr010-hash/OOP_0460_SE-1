// CS25407406 - Practical Session No. 4
// Shape superclass. Subclasses override area() and toString().

public abstract class Shape {
    private final String name;

    protected Shape(String name) {
        this.name = name;
    }

    public abstract double area();   // overridden by every subclass

    @Override
    public String toString() {
        return String.format("%-10s area = %.2f", name, area());
    }
}
