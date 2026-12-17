
class Vehicle {

    static int totalVehicles = 0;

    String registrationNumber;
    String vehicleType;

    Vehicle(String registrationNumber, String vehicleType) {
        this.registrationNumber = registrationNumber;
        this.vehicleType = vehicleType;

        totalVehicles++;
    }

    void displayDetails() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("-------------------------");
    }

    static boolean sameCategory(Vehicle v1, Vehicle v2) {
        return v1.vehicleType.equalsIgnoreCase(v2.vehicleType);
    }

    static int getTotalVehicles() {
        return totalVehicles;
    }
}

public class VehicleRentalManagementSystem {

    public static void main(String[] args) {

        Vehicle v1 = new Vehicle("TN38AB1234", "Car");
        Vehicle v2 = new Vehicle("TN38CD5678", "Bike");
        Vehicle v3 = new Vehicle("TN38EF9012", "Bus");
        Vehicle v4 = new Vehicle("TN38GH3456", "Car");

        v1.displayDetails();
        v2.displayDetails();
        v3.displayDetails();
        v4.displayDetails();

        System.out.println("Total Registered Vehicles: "
                + Vehicle.getTotalVehicles());

        System.out.println("V1 and V2 Same Category: "
                + Vehicle.sameCategory(v1, v2));

        System.out.println("V1 and V4 Same Category: "
                + Vehicle.sameCategory(v1, v4));
    }
}
