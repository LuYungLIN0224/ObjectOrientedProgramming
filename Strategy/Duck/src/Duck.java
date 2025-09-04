public abstract class Duck {
    FlyBehavior flyBehavior;
    QuackBehavior quackBehavior;
    public void Duck(){

    };
    public abstract void display();
    public void performFly(){
        flyBehavior.fly();
    }
    public void performQuack(){
        quackBehavior.quack();
    }
    public void setFlyBehavior(FlyBehavior fb){
        flyBehavior=fb;
    }
    public void setQuackBehavior(QuackBehavior qb){
        quackBehavior=qb;
    }
    public void swim(){
        System.out.println("All ducks can swim");
    }
}
class MallardDuck extends Duck{
    public  MallardDuck(){
        quackBehavior=new Quack();
        flyBehavior=new FlyWithWings();
    }
    @Override
    public void display() {
        System.out.println("I am MallardDuck");
    }
}
class RedHeadDuck extends Duck{
    public RedHeadDuck(){
        quackBehavior=new Quack();
        flyBehavior=new FlyWithWings();
    }
    @Override
    public void display() {
        System.out.println("I am ReadHeadDuck");
    }
}
class RubberDuck extends Duck{
    public RubberDuck(){
        quackBehavior=new Squeak();
        flyBehavior=new FlyNoWings();
    }
    @Override
    public void display() {
        System.out.println("I am RubberDuck");
    }
}
class DecoyDuck extends Duck{
    public DecoyDuck(){
        quackBehavior=new MuteQuack();
        flyBehavior=new FlyNoWings();
    }
    @Override
    public void display() {
        System.out.println("I am DecoyDuck");
    }
}
class ModelDuck extends Duck{
    public ModelDuck(){
        quackBehavior=new MuteQuack();
        flyBehavior=new FlyNoWings();
    }
    @Override
    public void display() {
        System.out.println("I am ModelDuck");
    }
}
