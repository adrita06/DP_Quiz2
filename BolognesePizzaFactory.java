public class BolognesePizzaFactory extends PizzaFactory{    
    public PizzaStrategy createPizza(){
        return new BolognesePizzaStrategy();
    }
    
}
