interface Shape {
    void draw();
}
public abstract class AbstractFactory {
    abstract Shape getShape (String shapeType);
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
class RoundedCircle implements Shape{
    public void draw(){
        System.out.println("Inside Roundedcircle::draw() method");
    }
}

class RoundedSquare implements Shape{
    public void draw(){
        System.out.println("Inside RoundedSquare::draw() method");
    }
}

class FactoryProducer {
    public static AbstractFactory getFactory(boolean rounded) {
        if (rounded) {
            return new RoundedShapeFactory();
        } else {
            return new ShapeFactory();
        }
    }
}


class RoundedShapeFactory extends AbstractFactory{
    public Shape getShape(String shapeType){
        if (shapeType==null){
            return null;
        }
        if (shapeType.equalsIgnoreCase("RoundedCircle")){
            return new RoundedCircle();
        }
        else if (shapeType.equalsIgnoreCase("RoundedSquare")){
            return new RoundedSquare();
        }
        else {
            return null;
        }
    }
}

class ShapeFactory extends AbstractFactory{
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
       else{
           return null;
        }
    }

}