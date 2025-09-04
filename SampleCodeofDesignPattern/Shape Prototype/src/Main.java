public class Main {
    public static void main(String[] args) {
        ShapeManager.addShape("rectangle", new Rectangle(10, 20));
        ShapeManager.addShape("circle", new Circle(5));

        Shape rectangle1 = ShapeManager.getShape("rectangle");
        rectangle1.draw();  // Output: Drawing a rectangle with width 10 and height 20

        Shape rectangle2 = ShapeManager.getShape("rectangle");
        rectangle2.draw();  // Output: Drawing a rectangle with width 10 and height 20

        Shape circle1 = ShapeManager.getShape("circle");
        circle1.draw();     // Output: Drawing a circle with radius 5

        Shape circle2 = ShapeManager.getShape("circle");
        circle2.draw();     // Output: Drawing a circle with radius 5
    }
}