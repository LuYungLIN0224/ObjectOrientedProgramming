import java.util.HashMap;
import java.util.Map;

// The prototype interface
interface Shape {
    void draw();
    Shape clone();
}

// A concrete implementation of the prototype interface
class Rectangle implements Shape {
    private int width;
    private int height;

    public Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public void draw() {
        System.out.println("Drawing a rectangle with width " + width + " and height " + height);
    }

    public Shape clone() {
        return new Rectangle(width, height);
    }
}

// A concrete implementation of the prototype interface
class Circle implements Shape {
    private int radius;

    public Circle(int radius) {
        this.radius = radius;
    }

    public void draw() {
        System.out.println("Drawing a circle with radius " + radius);
    }

    public Shape clone() {
        return new Circle(radius);
    }
}

// The prototype manager that keeps a map of prototypes
class ShapeManager {
    private static Map<String, Shape> shapeMap = new HashMap<>();

    // Adds a prototype to the map
    public static void addShape(String name, Shape shape) {
        shapeMap.put(name, shape);
    }

    // Gets a prototype from the map and clones it
    public static Shape getShape(String name) {
        return shapeMap.get(name).clone();
    }
}

// The client code that uses the prototype manager

