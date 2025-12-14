public abstract class Pizzeria {
    
    public Pizzeria(){}

    public Pizza commenderPizza(String type){
        Pizza pizza=this.creerPizza(type);
        pizza.Preparer();
        pizza.Cuire();
        pizza.Couper();
        pizza.Emballer();
        return pizza;
    }

    public abstract Pizza creerPizza(String type);
}
