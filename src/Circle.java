public class Circle extends Shape {
    private double radius;

    public Circle(){

    }
    public Circle(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) throws IllegalArgumentException{
        if (radius <= 0){
            throw new IllegalArgumentException("Radius must be bigger than 0");
        }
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
