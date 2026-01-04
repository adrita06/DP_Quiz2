import java.util.Scanner;

public abstract class PizzaFactory {

    Scanner scanner = new Scanner(System.in);
    public PizzaStrategy preparePizza() {
        PizzaStrategy pizza = createPizza(); 
        int size = askSize();
        pizza.setSize(size);
        boolean ExtraCheese = askForExtraCheese();
        if(ExtraCheese){
            pizza = new ExtraCheeseDecorator(pizza);
        }
        return pizza;
    }

    public abstract PizzaStrategy createPizza();

    public int askSize(){
        int input = 0;
        while (true) {
            System.out.println("Enter pizza size:\n1. 8-inch\n2. 12-inch");
            if (scanner.hasNextInt()) {
                input = scanner.nextInt();
                if (input == 1) return 8;
                if (input == 2) return 12;
            } else {
                System.out.println("Invalid entry. Please select again."); 
                continue;
            }
        }

    }

    public boolean askForExtraCheese(){
        int input = 0;
        while (true) {
            System.out.println("Do you want Extra Cheese:\n1. Yes\n2. No");
            if (scanner.hasNextInt()) {
                input = scanner.nextInt();
                if (input == 1) return true;
                if (input == 2) return false;
            } else {
                System.out.println("Invalid entry. Please select again."); 
                continue;
            }
        }

    }


   
}
