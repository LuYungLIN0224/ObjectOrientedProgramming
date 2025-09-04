import java.util.Scanner;

abstract class Shape {
    abstract double getArea();
}

class Circle extends Shape {
    double radius;

    Circle(double r) {
        radius = r;
    }

    @Override
    double getArea() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {
    double width, length;

    Rectangle(double w, double l) {
        width = w;
        length = l;
    }

    @Override
    double getArea() {
        return width * length;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter shape (circle or rectangle): ");
        String shapeType = scanner.nextLine();

        Shape shape;
        if (shapeType.equalsIgnoreCase("circle")) {
            System.out.println("Enter radius: ");
            double radius = scanner.nextDouble();
            shape = new Circle(radius);
        } else {
            System.out.println("Enter width: ");
            double width = scanner.nextDouble();
            System.out.println("Enter length: ");
            double length = scanner.nextDouble();
            shape = new Rectangle(width, length);
        }

        double area = shape.getArea();
        System.out.println("Area: " + area);
    }
}
