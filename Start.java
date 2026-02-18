public class Start {
    public static void main(String[] args) {

        // Create Burger object using parameterized constructor
        Burger burger1 = new Burger(2, 250.0, "Cheese Burger");

        // Create Pizza object using parameterized constructor
        Pizza pizza1 = new Pizza("Large", 500.0, "Pepperoni Pizza");

        // Show details
        System.out.println("Burger Details:");
        burger1.showDetails();

        System.out.println("Pizza Details:");
        pizza1.showDetails();
    }
}
