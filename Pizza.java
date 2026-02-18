class Pizza extends FoodItem {
    String size;

    // Default constructor
    Pizza() {
        super();
        size = "Medium";
    }

    // Parameterized constructor
    Pizza(String size, double price, String name) {
        super(price, name);
        this.size = size;
    }

    // Override showDetails
    void showDetails() {
        super.showDetails();
        System.out.println("Size: " + size);
        System.out.println("--------------------------");
    }
}
