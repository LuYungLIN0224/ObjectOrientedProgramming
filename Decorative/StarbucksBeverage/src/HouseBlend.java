public class HouseBlend extends Beverage{
    @Override
    public Size getSize() {
        return super.getSize();
    }

    public HouseBlend(){
        description="House Blend Coffee";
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
        return cost+.89;
    }
}
