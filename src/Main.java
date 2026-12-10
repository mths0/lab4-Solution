import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        // Circles
        System.out.println("Circles: ");
        String circleMessage = "Please Enter radius ";
        Circle circle1 = new Circle();
        Circle circle2 = new Circle();
        Circle circle3 = new Circle();

        // Take user input and setting radius
        circle1.setRadius(scanDouble(circleMessage, scanner));
        circle2.setRadius(scanDouble(circleMessage, scanner));
        circle3.setRadius(scanDouble(circleMessage, scanner));

        // Printing Calculation
        System.out.println(circle1);
        System.out.println(circle2);
        System.out.println(circle3);

        System.out.println();

        // Rectangles
        System.out.println("Rectangles: ");
        String widthMessage = "Please Enter width ";
        String heightMessage = "Please Enter height ";
        Rectangle rectangle1 = new Rectangle();
        Rectangle rectangle2 = new Rectangle();
        Rectangle rectangle3 = new Rectangle();

        // Take user input for height and width
        rectangle1.setHeight(scanDouble(heightMessage, scanner));
        rectangle1.setWidth(scanDouble(widthMessage, scanner));

        rectangle2.setHeight(scanDouble(heightMessage, scanner));
        rectangle2.setWidth(scanDouble(widthMessage, scanner));

        rectangle3.setHeight(scanDouble(heightMessage, scanner));
        rectangle3.setWidth(scanDouble(widthMessage, scanner));

        // Printing Calculation
        System.out.println(rectangle1);
        System.out.println(rectangle2);
        System.out.println(rectangle3);

        System.out.println();
// ------------------------------

        // Rectangles
        System.out.println("Triangles: ");
        String baseMessage = "Please Enter base ";
        Triangle triangle1 = new Triangle();
        Triangle triangle2 = new Triangle();
        Triangle triangle3 = new Triangle();

        // Take user input for height and base
        triangle1.setHeight(scanDouble(heightMessage, scanner));
        triangle1.setBase(scanDouble(baseMessage, scanner));

        triangle2.setHeight(scanDouble(heightMessage, scanner));
        triangle2.setBase(scanDouble(baseMessage, scanner));

        triangle3.setHeight(scanDouble(heightMessage, scanner));
        triangle3.setBase(scanDouble(baseMessage, scanner));

        // Printing Calculation
        System.out.println(triangle1);
        System.out.println(triangle2);
        System.out.println(triangle3);

    }

    public static double scanDouble(String message, Scanner scanner) {
        double input = 0;
        do {
            try {
                System.out.print(message);
                input = scanner.nextDouble();
                if (input <= 0){
                    System.out.println("Please enter a positive number");
                }
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            } catch (InputMismatchException e) {
                System.out.println("Please Enter a number ");
                scanner.nextLine();
            }
        } while (input <= 0);
        return input;
    }
}