public interface FlyBehavior {
    public void fly();
}
class FlyWithWings implements FlyBehavior{
    @Override
    public void fly() {
        System.out.println("I'm flying" );
    }
}

class FlyNoWings implements FlyBehavior{
    @Override
    public void fly() {
        System.out.println("I can't fiy");
    }
}
class FlyRocketPowered implements  FlyBehavior{
    @Override
    public void fly() {
        System.out.println("I'm fly with a rocket");
    }
}

