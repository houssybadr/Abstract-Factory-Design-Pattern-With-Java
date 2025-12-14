public class PizzaFruitsDeMer extends Pizza{    
    public PizzaFruitsDeMer(FabriquantIngredientPizza fabriquantIngredientPizza){
        super(fabriquantIngredientPizza);
    }

    @Override
    public void Preparer(){
        System.out.println("Préparation de " + this.getNom());
        this.pate = fabriquantIngredientPizza.creerPate();
        this.sauce = fabriquantIngredientPizza.creerSauce();
        this.moule = fabriquantIngredientPizza.creerMoule();
    }
}
