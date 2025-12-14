public class PizzeriaBrest extends Pizzeria {

    @Override
    public Pizza creerPizza(String type) {
        Pizza pizza = null;
        FabriquantIngredientPizza fabriquant = new FabriquantIngredientPizzaBrest();

        if (type.equals("fromage")) {
            pizza =new PizzaFromage(fabriquant);
            pizza.setNom("Pizza au fromage style Brest");
        } else if (type.equals("vegetarienne")) {
            pizza= new PizzaVegetarienne(fabriquant);
            pizza.setNom("Pizza végétarienne style Brest");
        } else if (type.equals("fruits de mer")) {
            pizza= new PizzaFruitsDeMer(fabriquant);
            pizza.setNom("Pizza aux fruits de mer style Brest");
        } else if (type.equals("poivrons")) {
            pizza =new PizzaPoivrons(fabriquant);
            pizza.setNom("Pizza aux poivrons style Brest");
        }
        return pizza;
    }
}
