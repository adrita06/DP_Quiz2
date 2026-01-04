class BolognesePizzaStrategy extends PizzaStrategy{
    @Override
    String addSauce() {
         return "Adding Bolognese sauce\n";
    }

    @Override
    String addToppings() {
        return "Adding ground beef, onions, and cheese\n";
    }
}