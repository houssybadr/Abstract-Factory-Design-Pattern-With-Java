public abstract class Pizza{
    protected String nom;
    protected Moule moule;
    protected Sauce sauce;
    protected Pate pate;
    protected Fromage fromage;
    protected Poivrons poivrons;
    protected Legume legumes[];
    protected FabriquantIngredientPizza fabriquantIngredientPizza;

    public Pizza(FabriquantIngredientPizza fabriquantIngredientPizza){
        this.fabriquantIngredientPizza=fabriquantIngredientPizza;
    }

    public abstract void Preparer();
    public void Cuire(){
        System.out.println(this.nom+" : En train d'etre cuire");
    }

    public void Couper(){
        System.out.println(this.nom+" : En train d'etre couper");
    }

    public void Emballer(){
        System.out.println(this.nom+" : En train d'etre emballer");
    }

    public String getNom(){
        return this.nom;
    }

    public void setNom(String nom){
        this.nom=nom;
    }
}