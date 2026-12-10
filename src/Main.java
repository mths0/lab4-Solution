public class Main {
    public static void main(String[] args) {


        // Circles
        System.out.println("Circles: ");
        Circle circle1 = new Circle(3.2);
        Circle circle2 = new Circle(5);
        Circle circle3 = new Circle(18);
        System.out.println(circle1);
        System.out.println(circle2);
        System.out.println(circle3);

        System.out.println();

        // Rectangles
        System.out.println("Rectangles: ");
        Rectangle rectangle1 = new Rectangle(12, 12);
        Rectangle rectangle2 = new Rectangle(5.43, 7);
        Rectangle rectangle3 = new Rectangle(8, 4.88);
        System.out.println(rectangle1);
        System.out.println(rectangle2);
        System.out.println(rectangle3);

        System.out.println();

        // Rectangles
        System.out.println("Triangles: ");
        Triangle triangle1 = new Triangle(3, 12);
        Triangle triangle2 = new Triangle(5.39, 7);
        Triangle triangle3 = new Triangle(1, 4.43);
        System.out.println(triangle1);
        System.out.println(triangle2);
        System.out.println(triangle3);

    }
}