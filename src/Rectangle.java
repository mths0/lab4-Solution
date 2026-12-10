public class Rectangle extends Shape {
    private double height;
    private double width;


    public Rectangle() {
    }

    public Rectangle(double height, double width) {
        this.height = height;
        this.width = width;
    }


    @Override
    public double calculateCircumference() {
        return 2 * (width + height);
    }

    @Override
    public double calculateArea() {
        return width * height;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        if (height <= 0) {
            throw new IllegalArgumentException("Height must be bigger than 0");
        }
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        if (width <= 0) {
            throw new IllegalArgumentException("width must be bigger than 0");
        }
        this.width = width;
    }

    @Override
    public String toString() {
        return "Rectangle with height=" + height + " width=" + width + " Perimeter=" + calculateCircumference() + " Area=" + calculateArea();
    }
}
