public class FactoryPatternDemo {
    public static void main(String[] args){
        Main shapefactory=new Main();
        Shape shape1=shapefactory.getShape("circle");
        shape1.draw();
        Shape shape2=shapefactory.getShape("square");
        shape2.draw();
    }
}
