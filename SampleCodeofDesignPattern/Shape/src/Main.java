import java.util.concurrent.Callable;
import java.util.Scanner;

abstract class Shape{
    Shape(){};

    /*Shape(double a,double b) {
        width=a;
        height=b;
    }*/
    void setWidth(double w) {
        width=w;
    }
    void setHeight(double h) {
        height=h;
    }
    abstract double area();
    abstract void draw();
    protected
    double width;
    double height;
}
class Rectangle extends Shape{
    @Override
    double area() {
        return width*height;
    }

    @Override
    void draw() {
        for (int i=0;i<height;i++) {
            for (int j=0;j<width;j++){
                if (i==0 ||j==0||i==height-1||j==width-1){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println("\n");
        }
    }
}
class Circle extends Shape{
    @Override
    double area() {
        return width*width*3.14;
    }
    void draw() {
        for (int i=0;i<height;i++) {
            for (int j=0;j<width;j++){
                if (i==0 ||j==0||i==height-1||j==width-1){
                    System.out.println("*");
                }
            }
            System.out.println("\n");
        }
    }
}

class Triangle extends Shape{
    @Override
    double area() {
        return width*height/2;
    }
    void draw() {
        for (double i=1;i<=width;i++) {
            for (double j=width;j>i;j--){
               System.out.print(" ");
            }
            for (double j=0.0;j<2*i-1;j++) {
                if(j==0||j==2*i-2||i==width) {
                    System.out.print("*");
                }
                else {
                    System.out.print(" ");
                }
            }
            System.out.println("\n");
        }
    }
}


public class Main {
    public static void main(String[] args) {
        // double num1,num2;
        Scanner scanner=new Scanner(System.in);
        System.out.println("Plaese enter what class you want");
        String shapeType=scanner.nextLine();
        if (shapeType.equalsIgnoreCase("circle")){
            System.out.println("Plaese enter yor width");
            double num1= scanner.nextDouble();
            Circle circle=new Circle();
            circle.setWidth(num1);
            System.out.println(circle.area());
            circle.draw();
        }
        else if (shapeType.equalsIgnoreCase("rectangle")){
            System.out.println("Plaese enter yor width and height");
            double num1= scanner.nextDouble();
            double num2= scanner.nextDouble();
            Rectangle rectangle=new Rectangle();
            rectangle.setWidth(num1);
            rectangle.setHeight(num2);
            System.out.println(rectangle.area());
            rectangle.draw();
        }
        else if (shapeType.equalsIgnoreCase("triangle")) {
            System.out.println("Plaese enter yor width and height");
            double num1= scanner.nextDouble();
            double num2= scanner.nextDouble();
            Triangle triangle=new Triangle();
            triangle.setWidth(num1);
            triangle.setHeight(num2);
            System.out.println(triangle.area());
            triangle.draw();
        }

    }
}