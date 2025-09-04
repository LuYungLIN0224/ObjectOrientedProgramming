interface  Quackbehavior{
    public void quack();
}
class Quack implements Quackbehavior{
    public void quack(){
        System.out.println("Quack");
    }
}
class Squeak implements Quackbehavior{
    public void quack(){
        System.out.println("Squeak");
    }
}