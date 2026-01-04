import java.util.Scanner;

abstract class PizzaStrategy{
    int  size = 8;
    Scanner scanner = new Scanner(System.in);
    public String makePizza(){
        return buildPizza();
    }
    public final String buildPizza(){
        setSize(size);
        return prepareDough() + addSauce() + addToppings() + bakePizza() + slicePizza();
    }
    abstract String addSauce();
    abstract String addToppings();
    public String slicePizza(){
        int slices = (size==8?6:8);
        return "Slicing the pizza into " + slices + " slices\n";
    }
    String prepareDough(){
        return "Preparing the dough\n";
    }
    String bakePizza(){
        return "Baking the pizza\n";
    }
    public void setSize(int size){
        this.size = size;
    }
    public String askForExtraCheese(){
        int input = 0;
        while (true) {
            System.out.println("Do you want extra cheese:\n1. Yes\n2. No");
            if (scanner.hasNextInt()) {
                input = scanner.nextInt();
                if (input == 1) return "Yes";
                if (input == 2) return "No";
            } else {
                System.out.println("Invalid entry. Please select again."); 
                continue;
            }
        }
    }
}