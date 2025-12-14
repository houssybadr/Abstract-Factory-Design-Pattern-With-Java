public class FabriquantIngredientPizzaStarsburg implements FabriquantIngredientPizza{

    @Override
    public Pate creerPate() {
        return new PateSoufle();
    }

    @Override
    public Moule creerMoule() {
        return new MoulesSurgeles();
    }

    @Override
    public Sauce creerSauce() {
        return new SauceTomateCerise();
    }

    @Override
    public Legume[] creerLegume() {
        return new Legume[]{new LegumeStrasburg()};
    }

    @Override
    public Poivrons creerPoivrons() {
        return new PoivronsStarsburg();
    }

    @Override
    public Fromage creerFromage() {
        return new Mozarella();
    }
    
}
