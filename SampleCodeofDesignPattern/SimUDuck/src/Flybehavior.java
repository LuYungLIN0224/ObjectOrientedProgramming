interface Flybehavior{
    public void fly();
}
class FlyWithWings implements Flybehavior{
    public void fly(){
        System.out.println("I can fly");
    }
}
class FlyNoWays implements Flybehavior{
    public void fly(){
        System.out.println("I can't fly");
    }
}