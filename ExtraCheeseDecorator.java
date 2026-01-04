public class ExtraCheeseDecorator extends PizzaDecorator{

    public ExtraCheeseDecorator(PizzaStrategy pizzaStrategy){
        super(pizzaStrategy);
    }

    public String makePizza(){
        return pizzaStrategy.makePizza() + "With Extra Cheese\n";
    }
    
}
