public class PizzaTextDrive {
    public static void main(String[] args) {
        PizzaStore nyStore=new NYPizzaStore();
        PizzaStore chiStore=new ChiPizzaStore();
        Pizza pizza= nyStore.OrderPizza("cheese");
        System.out.println("Ethan ordered a "+pizza.getName()+"\n");
        pizza= chiStore.OrderPizza("cheese");
        System.out.println("Joel ordered a "+pizza.getName()+"\n");
    }
}