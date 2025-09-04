public class MiniDuckSimulator {
    public static void main(String[] args) {
        Duck mallard =new MallardDuck();
        mallard.performQuack();
        mallard.performFly();
        Duck redhead =new RedHeadDuck();
        redhead.performQuack();
        redhead.performFly();
        Duck decoy=new DecoyDuck();
        decoy.performQuack();
        decoy.performFly();
        Duck rubber=new RubberDuck();
        rubber.performQuack();;
        rubber.performFly();
        Duck model=new ModelDuck();
        model.performQuack();
        model.performFly();
        model.setFlyBehavior(new FlyRocketPowered());//dynamical
        model.performFly();
    }
}