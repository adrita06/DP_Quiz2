class MargaritaPizzaStrategy extends PizzaStrategy {
    @Override
    String addSauce() {
        return "Adding tomato sauce\n";
    }

    @Override
    String addToppings() {
        return "Adding mozzarella cheese and fresh basil\n";
    }
}