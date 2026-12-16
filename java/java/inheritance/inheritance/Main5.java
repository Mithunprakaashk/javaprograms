package inheritance;


class Product {
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    double finalPrice() {
        
        return price;
    }

    void display() {
        System.out.println("Product ID: " + id);
        System.out.println("Product Name: " + name);
        System.out.println("Price: " + price);
    }
}

class ElectronicProduct extends Product {
    int warrantyMonths;
    String brand;

    ElectronicProduct(int id, String name, double price,
                      int warrantyMonths, String brand) {

        super(id, name, price);

        this.warrantyMonths = warrantyMonths;
        this.brand = brand;
    }

    double finalPrice() {
        
        return super.finalPrice() +
               (super.finalPrice() * 18 / 100);
    }

    void display() {
        super.display();

        System.out.println("Warranty: " + warrantyMonths);
        System.out.println("Brand: " + brand);
    }
}

class Smartphone extends ElectronicProduct {
    int ram;
    int storage;
    int battery;
    double exchangeDiscount;

    Smartphone(int id, String name, double price,
               int warranty, String brand,
               int ram, int storage, int battery,
               double exchangeDiscount) {

        super(id, name, price, warranty, brand);

        this.ram = ram;
        this.storage = storage;
        this.battery = battery;
        this.exchangeDiscount = exchangeDiscount;
    }

    double finalPrice() {
        
        return super.finalPrice() - exchangeDiscount;
    }

    void display() {
        super.display();

        System.out.println("RAM: " + ram + " GB");
        System.out.println("Storage: " + storage + " GB");
        System.out.println("Battery: " + battery + " mAh");
        System.out.println("Exchange Discount: " +
                           exchangeDiscount);

        System.out.println("Final Price: " + finalPrice());
    }
}

public class Main5 {
    public static void main(String[] args) {

        Smartphone s1 = new Smartphone(
            101,
            "Samsung Galaxy",
            30000,
            12,
            "Samsung",
            8,
            128,
            5000,
            2000
        );

        s1.display();
    }
}
