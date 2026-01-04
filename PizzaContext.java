public class PizzaContext {
    private PizzaStrategy pizzaStrategy;

    public PizzaContext(PizzaStrategy pizzaStrategy){
        this.pizzaStrategy = pizzaStrategy;
    }

    public void setPizzaStrategy(PizzaStrategy pizzaStrategy){
        this.pizzaStrategy = pizzaStrategy;
    }

    public PizzaStrategy getPizzaStrategy(){
        return pizzaStrategy;
    }

    public String executePizzaStrategy(){
        return pizzaStrategy.makePizza();
    }

    
}
