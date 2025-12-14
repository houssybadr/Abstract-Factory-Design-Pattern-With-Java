public class PizzeriaStarsburg extends Pizzeria {

    @Override
    public Pizza creerPizza(String type) {
        Pizza pizza = null;
        FabriquantIngredientPizza fabriquant = new FabriquantIngredientPizzaStarsburg();

        if (type.equals("fromage")) {
            pizza= new PizzaFromage(fabriquant);
            pizza.setNom("Pizza au fromage style Starsburg");
        } else if (type.equals("vegetarienne")) {
            pizza =new PizzaVegetarienne(fabriquant);
            pizza.setNom("Pizza végétarienne style Starsburg");
        } else if (type.equals("fruits de mer")) {
            pizza =new PizzaFruitsDeMer(fabriquant);
            pizza.setNom("Pizza aux fruits de mer style Starsburg");
        } else if (type.equals("poivrons")) {
            pizza =new PizzaPoivrons(fabriquant);
            pizza.setNom("Pizza aux poivrons style Starsburg");
        }
        return pizza;
    }
}
