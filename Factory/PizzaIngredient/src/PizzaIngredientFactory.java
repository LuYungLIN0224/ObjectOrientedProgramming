public interface PizzaIngredientFactory {
    public Dough createDough();
    public Sauce createSauce();
    public Cheese createCheese();
    public Veggies[] createVeggies();
    public Pepperoni createPepperoni();
    public  Clams createClam();
}
class ChicagoPizzaIngredientFactory implements PizzaIngredientFactory{
    public Dough createDough(){
        return new ThickCrustDough();
    }
    public Sauce createSauce(){
        return new MarinaraSauce();
    }
    public Cheese createCheese(){
        return new MozzarellaCheese();
    }
    public Veggies[] createVeggies(){
        Veggies veggies[]={new BlackOlives(),new Spinach(),new Eggplant()};
        return veggies;
    }
    public Pepperoni createPepperoni(){
        return new SlicedPepperoni();
    }
    public  Clams createClam(){
        return  new FrozenClams();
    }
}
class NYPizzaIngredientFactory implements PizzaIngredientFactory{
    public Dough createDough(){
        return new ThinCrustDough();
    }
    public Sauce createSauce(){
        return new MarinaraSauce();
    }
    public Cheese createCheese(){
        return new ReggianoCheese();
    }
    public Veggies[] createVeggies(){
        Veggies veggies[]={new Garlic(),new Onion(),new Mushroom(),new RedPepper()};
        return veggies;
    }
    public Pepperoni createPepperoni(){
        return new SlicedPepperoni();
    }
    public  Clams createClam(){
        return  new FreshClams();
    }
}

