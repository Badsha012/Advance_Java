class FoodItem {
    double price;
    String name;

    // Default constructor
    FoodItem() {
        price = 0.0;
        name = "Unknown";
    }

    // Parameterized constructor
    FoodItem(double price, String name) {
        this.price = price;
        this.name = name;
    }

    // Method to show details
    void showDetails() {
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
    }
}
