public class DarkRoast extends Beverage{
    public DarkRoast(){
        description="Espresso";
    }
    public Size getSize() {
        return super.getSize();
    }

    @Override
    public double cost() {
        double cost=0.0;
        if (super.getSize()==Size.TALL){
            cost+=.10;
        }
        else if (super.getSize()==Size.GRANDE){
            cost+=.15;
        }
        else if (super.getSize()==Size.VENTI) {
            cost += .20;
        }
        return cost+.99;
    }
}





