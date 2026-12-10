public class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }


    @Override
    public double calculateCircumference() {
        return 2 * radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * (radius * radius);

    }

    @Override
    public String toString() {
        return "Circle with radius=" + radius + " Circumference=" + calculateCircumference() + " Area=" + calculateArea();
    }
}
