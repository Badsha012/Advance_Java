public class Start {
    public static void main(String[] args) {

        Burger burger1 = new Burger(2, 250.0, "Cheese Burger");

        
        Pizza pizza1 = new Pizza("Large", 500.0, "Pepperoni Pizza");

        
        System.out.println("Burger Details:");
        burger1.showDetails();

        System.out.println("Pizza Details:");
        pizza1.showDetails();
    }
}
