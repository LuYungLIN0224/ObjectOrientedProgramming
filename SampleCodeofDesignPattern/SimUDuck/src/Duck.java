

public abstract class Duck {
    Flybehavior Flybehavior;
    Quackbehavior Quackbehavior;
    public Duck(){

    }
    public abstract void display();
    public void performFly(){
        Flybehavior.fly();
    }
    public void performQuack(){
        Quackbehavior.quack();
    }
    public void swim(){
        System.out.println("All ducks can swim");
    }
}
class BruceDuck extends Duck{
    public BruceDuck(){
        Quackbehavior=new Quack();
        Flybehavior=new FlyWithWings();
    }
    public void display(){
        System.out.println("I am Bruce");
    }
}
