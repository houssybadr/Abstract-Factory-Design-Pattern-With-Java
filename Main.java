public class Main {
    public static void main(String[] args) {
        Pizzeria boutiqueBrest = new PizzeriaBrest();
        Pizzeria boutiqueStrasbourg = new PizzeriaStarsburg();

        Pizza pizza = boutiqueBrest.commenderPizza("fromage");
        System.out.println("J'ai commandé une " + pizza.getNom() + "\n");

        pizza = boutiqueStrasbourg.commenderPizza("fromage");
        System.out.println("J'ai commandé une " + pizza.getNom() + "\n");

        pizza = boutiqueBrest.commenderPizza("fruits de mer");
        System.out.println("J'ai commandé une " + pizza.getNom() + "\n");

        pizza = boutiqueStrasbourg.commenderPizza("vegetarienne");
        System.out.println("J'ai commandé une " + pizza.getNom() + "\n");
    }
}
