public class FabriquantIngredientPizzaBrest implements FabriquantIngredientPizza {

    @Override
    public Pate creerPate() {
        return new PateFine();
    }

    @Override
    public Moule creerMoule() {
        return new MouleFraiche();
    }

    @Override
    public Sauce creerSauce() {
        return new SauceMarinara();
    }

    @Override
    public Legume[] creerLegume() {
        return new Legume[]{new LegumeBrest()};
    }

    @Override
    public Poivrons creerPoivrons() {
        return new PoivronsVert();
    }

    @Override
    public Fromage creerFromage() {
        return new ParmigiannoReggiano();
    }
    
}
