public class PizzaFromage extends Pizza{
    
    public PizzaFromage(FabriquantIngredientPizza fabriquantIngredientPizza){
        super(fabriquantIngredientPizza);
    }

    @Override
    public void Preparer(){
        System.out.println("Préparation de "+this.getNom());
        this.pate=fabriquantIngredientPizza.creerPate();
        this.sauce= fabriquantIngredientPizza.creerSauce();
        this.moule=fabriquantIngredientPizza.creerMoule();
        this.fromage = fabriquantIngredientPizza.creerFromage();
    }
}
