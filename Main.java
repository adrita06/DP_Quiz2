public class Main{
    public static void main(String[] args) {
        PizzaFactory factory = new MargaritaPizzaFactory();
        PizzaStrategy pizza = factory.preparePizza();
        pizza.setSize(0);
        PizzaContext pizzaContext = new PizzaContext(pizza);
        System.out.println(pizzaContext.executePizzaStrategy());

        

        PizzaStrategy extraCheese = new ExtraCheeseDecorator(pizza);
        pizzaContext.setPizzaStrategy(extraCheese);
        System.out.println(pizzaContext.executePizzaStrategy());
    }
}