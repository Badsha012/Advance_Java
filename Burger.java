class Burger extends FoodItem {
    int numberOfPatties;

    // Default constructor
    Burger() {
        super();
        numberOfPatties = 1;
    }

    // Parameterized constructor
    Burger(int numberOfPatties, double price, String name) {
        super(price, name);
        this.numberOfPatties = numberOfPatties;
    }

    // Override showDetails
    void showDetails() {
        super.showDetails();
        System.out.println("Number of Patties: " + numberOfPatties);
        System.out.println("--------------------------");
    }
}
