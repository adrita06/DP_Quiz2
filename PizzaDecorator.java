public class PizzaDecorator extends PizzaStrategy{
    protected PizzaStrategy pizzaStrategy;
    public PizzaDecorator(PizzaStrategy pizzaStrategy){
        this.pizzaStrategy = pizzaStrategy;
    }

    String addSauce() {
        return pizzaStrategy.addSauce();
    }

    @Override
    String addToppings() {
        return pizzaStrategy.addToppings();
    }
    
    public String makePizza(){
        return pizzaStrategy.makePizza();
    }    
}
