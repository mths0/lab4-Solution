public class Triangle extends Shape {
    private double height;
    private double base;

    public Triangle(double height, double base) {
        this.height = height;
        this.base = base;
    }

    @Override
    public double calculateCircumference() {
        return base * 3; // because of the equilateral
    }

    @Override
    public double calculateArea() {
        return (base * height) / 2;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    @Override
    public String toString() {
        return "Rectangle with height=" + height + " base=" + base + " Perimeter=" + calculateCircumference() + " Area=" + calculateArea();
    }

}
