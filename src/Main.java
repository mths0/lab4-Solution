import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String menu = """
                \n\n
                Hello to Shape Builder.
                1- To make Circle
                2- To make Rectangle
                3- To make Triangle
                4- To exit
                """;
        String circleMessage = "Please Enter radius ";
        String widthMessage = "Please Enter width ";
        String heightMessage = "Please Enter height ";
        String baseMessage = "Please Enter base ";


        int userInput = 0;

        do {
            System.out.println(menu);
            try {
                userInput = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Enter a number");
                scanner.nextLine();
            }

            switch (userInput) {
                case 1: {
                    // Circles
                    System.out.println("Circles: ");
                    Circle circle = new Circle();
                    // Take user input and setting radius
                    circle.setRadius(scanDouble(circleMessage, scanner));

                    // Printing Calculation
                    System.out.println(circle);

                }
                break;
                case 2: {
                    System.out.println("Rectangles: ");
                    Rectangle rectangle1 = new Rectangle();
                    // Take user input for height and width
                    rectangle1.setHeight(scanDouble(heightMessage, scanner));
                    rectangle1.setWidth(scanDouble(widthMessage, scanner));
                    // Printing Calculation
                    System.out.println(rectangle1);

                }
                break;
                case 3: {
                    System.out.println("Triangles: ");
                    Triangle triangle1 = new Triangle();
                    // Take user input for height and base
                    triangle1.setHeight(scanDouble(heightMessage, scanner));
                    triangle1.setBase(scanDouble(baseMessage, scanner));
                    // Printing Calculation
                    System.out.println(triangle1);

                }
                break;
                case 4:
                    break;
                default:
                    System.out.println("Invalid number");
            }
        } while (userInput != 4);

    }

    public static double scanDouble(String message, Scanner scanner) {
        double input = 0;
        do {
            try {
                System.out.print(message);
                input = scanner.nextDouble();
                if (input <= 0) {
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