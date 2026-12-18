
class Vehicle {
    String vehicleName;
    int vehicleNumber;

    Vehicle(String name, int number) {
        vehicleName = name;
        vehicleNumber = number;
    }

    protected void calculateRent() {
        System.out.println("Rent not specified");
    }
}

class Car extends Vehicle {
    int days;

    Car(String name, int number, int days) {
        super(name, number);
        this.days = days;
    }

    @Override
    protected void calculateRent() {
        System.out.println("Car Name: " + vehicleName);
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Total Rent: " + (days * 2000));
    }
}


class Bike extends Vehicle {
    int days;

    Bike(String name, int number, int days) {
        super(name, number);
        this.days = days;
    }

    @Override
    protected void calculateRent() {
        System.out.println("Bike Name: " + vehicleName);
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Total Rent: " + (days * 500));
    }
}


class Bus extends Vehicle {
    int days;

    Bus(String name, int number, int days) {
        super(name, number);
        this.days = days;
    }

    @Override
    protected void calculateRent() {
        System.out.println("Bus Name: " + vehicleName);
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Total Rent: " + (days * 5000));
    }
}

public class Main {
    public static void main(String[] args) {

        Vehicle v;

        v = new Car("Honda", 101, 2);
        v.calculateRent();

        System.out.println();

        v = new Bike("Yamaha", 102, 2);
        v.calculateRent();

        System.out.println();

        v = new Bus("Volvo", 103, 2);
        v.calculateRent();
    }
}
