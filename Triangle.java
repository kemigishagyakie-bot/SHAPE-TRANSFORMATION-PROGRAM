public class Triangle extends Shape {
    private double sideA, sideB, sideC;

    public Triangle(double a, double b, double c) throws InvalidShapeException {
        if (a + b <= c || a + c <= b || b + c <= a) {
            throw new InvalidShapeException("Invalid sides for a triangle (Inequality Theorem violation).");
        }
        this.sideA = a;
        this.sideB = b;
        this.sideC = c;
    }

    @Override
    public double getArea() {
        double s = getPerimeter() / 2;
        return Math.sqrt(s * (s - sideA) * (s - sideB) * (s - sideC));
    }

    @Override
    public double getPerimeter() { return sideA + sideB + sideC; }

    @Override
    public void resize(double factor) {
        this.sideA *= factor;
        this.sideB *= factor;
        this.sideC *= factor;
    }
}