 interface Shape {
   void draw();
}
 class Circle implements Shape{
    public void draw(){
        System.out.println("Inside circle::draw() method");
    }
}

class Square implements Shape{
    public void draw(){
        System.out.println("Inside Square::draw() method");
    }
}
public class Main{
    public Shape getShape(String shapeType){
        if (shapeType==null){
            return null;
        }
        if (shapeType.equalsIgnoreCase("circle")){
            return new Circle();
        }
        else if (shapeType.equalsIgnoreCase("square")){
            return new Square();
        }
        return null;
    }

}