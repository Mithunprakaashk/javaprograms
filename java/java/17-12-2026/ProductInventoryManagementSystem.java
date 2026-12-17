
class Product {

    static double taxPercentage;

    String productId;
    String name;
    double price;

    static {
        taxPercentage = 18.0;
        System.out.println("Inventory Management System Loaded");
    }

    Product(String productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    static void setTaxPercentage(double tax) {
        taxPercentage = tax;
    }

    static double calculateFinalPrice(double price) {
        return price + (price * taxPercentage / 100);
    }

    void displayDetails() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + name);
        System.out.println("Product Price: " + price);
        System.out.printf("Final Price: %.2f%n",
                calculateFinalPrice(price));
        System.out.println("-------------------------");
    }
}

public class ProductInventoryManagementSystem {

    public static void main(String[] args) {

        Product p1 = new Product("P101", "Laptop", 50000);
        Product p2 = new Product("P102", "Mobile", 20000);
        Product p3 = new Product("P103", "Headphones", 5000);

        System.out.println("Initial Tax: " + Product.taxPercentage + "%");
        System.out.println("Initial Product Prices");

        p1.displayDetails();
        p2.displayDetails();
        p3.displayDetails();

        Product.setTaxPercentage(12.0);

        System.out.println("Revised Tax: " + Product.taxPercentage + "%");
        System.out.println("Updated Product Prices");

        p1.displayDetails();
        p2.displayDetails();
        p3.displayDetails();

        System.out.println("Price without creating product object: "
                + Product.calculateFinalPrice(1000));
    }
}
