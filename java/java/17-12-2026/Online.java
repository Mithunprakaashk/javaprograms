class Customer {

    static int totalProducts = 0;

    String name;
    int cartProducts = 0;

    Customer(String name) {
        this.name = name;
    }

    void addProduct() {
        cartProducts++;
        totalProducts++;
    }

    void displayCart() {
        System.out.println("Customer Name: " + name);
        System.out.println("Products in Cart: " + cartProducts);
        System.out.println("-------------------------");
    }

    static int getTotalProducts() {
        return totalProducts;
    }
}

public class Online{

    public static void main(String[] args) {

        Customer c1 = new Customer("Arun");
        Customer c2 = new Customer("Priya");
        Customer c3 = new Customer("Kumar");

        c1.addProduct();
        c1.addProduct();
        c1.addProduct();

        c2.addProduct();
        c2.addProduct();

        c3.addProduct();
        c3.addProduct();
        c3.addProduct();
        c3.addProduct();

        c1.displayCart();
        c2.displayCart();
        c3.displayCart();

        System.out.println("Overall Products Added: "
                + Customer.getTotalProducts());
    }
}
