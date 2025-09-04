public class ChiPizzaStore extends  PizzaStore{
    protected Pizza createPizza(String item){
        if (item.equals("cheese")){
            return new ChiStyleCheesePizza();
        }
        else return null;
    }
}
