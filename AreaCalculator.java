
import java.util.Scanner;

public class AreaCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Circle");
        System.out.println("2. Rectangle");
        System.out.println("3. Triangle");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        double area;

        switch (choice) {
            case 1:
                System.out.print("Enter radius: ");
                double r = sc.nextDouble();
                area = 3.14 * r * r;
                System.out.println("Area of Circle: " + area);
                break;

            case 2:
                System.out.print("Enter length and breadth: ");
                double l = sc.nextDouble();
                double b = sc.nextDouble();
                area = l * b;
                System.out.println("Area of Rectangle: " + area);
                break;

            case 3:
                System.out.print("Enter base and height: ");
                double base = sc.nextDouble();
                double height = sc.nextDouble();
                area = 0.5 * base * height;
                System.out.println("Area of Triangle: " + area);
                break;

            default:
                System.out.println("Invalid Choice");
        }
    }
}
