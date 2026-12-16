package inheritance;


class Vehicle {
    String regNo;
    String brand;
    double rent;

    Vehicle() {
        System.out.println("Vehicle Default Constructor");
    }

    Vehicle(String regNo, String brand, double rent) {
        this.regNo = regNo;
        this.brand = brand;
        this.rent = rent;

        System.out.println("Vehicle Parameterized Constructor");
    }

    Vehicle(Vehicle v) {
        regNo = v.regNo;
        brand = v.brand;
        rent = v.rent;

        System.out.println("Vehicle Copy Constructor");
    }
}

class Car extends Vehicle {
    int seats;
    boolean ac;

    Car() {
        super();
        System.out.println("Car Default Constructor");
    }

    Car(String regNo, String brand, double rent,
        int seats, boolean ac) {

        super(regNo, brand, rent);

        this.seats = seats;
        this.ac = ac;

        System.out.println("Car Parameterized Constructor");
    }

    Car(Car c) {
        super(c);

        seats = c.seats;
        ac = c.ac;

        System.out.println("Car Copy Constructor");
    }

    void calculateRent(int n) {
        double total = rent * n;

        if (ac == true) {
            total = total + (total * 10 / 100);
        }

        System.out.println("Total Rent: " + total);
    }

    void display() {
        System.out.println("Registration: " + regNo);
        System.out.println("Brand: " + brand);
        System.out.println("Rent: " + rent);
        System.out.println("Seats: " + seats);
        System.out.println("AC: " + ac);
    }
}

public class vehicle3 {
    public static void main(String[] args) {

    
        Car c1 = new Car("TN01AB1234", "BMW", 2000, 5, true);

        c1.display();
        c1.calculateRent(3);

        
        Car c2 = new Car();

        
        Car c3 = new Car(c1);

        c3.display();
        c3.calculateRent(2);

        
    }
}
