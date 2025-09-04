public class CalPizzaStore extends PizzaStore{
    protected Pizza createPizza(String item){
        if (item.equals("cheese")){
            return new CalStyleCheesePizza();
        }
        else return null;
    }
}
