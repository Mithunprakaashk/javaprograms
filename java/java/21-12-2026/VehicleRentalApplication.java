
abstract class Vehicle {
    final String registrationNumber;
    double rentalRate;

    Vehicle(String registrationNumber, double rentalRate) {
        this.registrationNumber = registrationNumber;
        this.rentalRate = rentalRate;
    }
    abstract double calculateRentalAmount(int days);
    void displayDetails() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Rental Rate per Day: " + rentalRate);
    }
}
class Car extends Vehicle {
double insuranceCharge;
Car(String registrationNumber, double rentalRate,
        double insuranceCharge) {
        super(registrationNumber, rentalRate);
        this.insuranceCharge = insuranceCharge;
    }@Override
    double calculateRentalAmount(int days) {
        return (rentalRate * days) + insuranceCharge;
    }
}
class Bike extends Vehicle {
double helmetCharge;
    Bike(String registrationNumber, double rentalRate,
        double helmetCharge) {
        super(registrationNumber, rentalRate);
        this.helmetCharge = helmetCharge;
    }
    @Override
    double calculateRentalAmount(int days) {
        return (rentalRate * days) + helmetCharge;
    }
}

public class VehicleRentalApplication {

    public static void main(String[] args) {
        Car car = new Car("CAR101", 2000, 500);
        Bike bike = new Bike("BIKE101", 500, 100);
        int days = 2;
        System.out.println("===== CAR DETAILS =====");
        car.displayDetails();
        System.out.println("Rental Days: " + days);
        System.out.println("Total Rental Amount: "
                           + car.calculateRentalAmount(days));
        System.out.println("\n===== BIKE DETAILS =====");
        bike.displayDetails();
        System.out.println("Rental Days: " + days);
        System.out.println("Total Rental Amount: "
                           + bike.calculateRentalAmount(days));
    }
}
