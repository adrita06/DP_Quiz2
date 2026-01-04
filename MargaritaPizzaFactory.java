public class MargaritaPizzaFactory extends PizzaFactory {
    public PizzaStrategy createPizza(){
        return new MargaritaPizzaStrategy();
    }
}
