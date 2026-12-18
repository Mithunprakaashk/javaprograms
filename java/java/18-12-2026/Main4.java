
class Vehicle {
    protected void startEngine() {
        System.out.println("Starting a general vehicle...");
    }

    protected double calculateMileage() {
        return 0.0;
    }
    public void displayVehicleDetails() {
        System.out.println("General Vehicle Details");
    }
    public final void serviceVehicle() {
        System.out.println("Vehicle servicing completed.");
    }
}


class PetrolCar extends Vehicle {

    @Override
    public void startEngine() {
        System.out.println("Petrol engine ignition started.");
    }

    @Override
    public double calculateMileage() {
        return 18.5;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Vehicle: Petrol Car");
        System.out.println("Mileage: " + calculateMileage() + " km/litre");
    }
}

class ElectricCar extends Vehicle {

    @Override
    public void startEngine() {
        System.out.println("Electric motor activated.");
    }

    @Override
    public double calculateMileage() {
        return 6.5;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Vehicle: Electric Car");
        System.out.println("Mileage: " + calculateMileage() + " km/kWh");
    }
}


class HybridCar extends Vehicle {

    @Override
    public void startEngine() {
        System.out.println("Petrol engine and electric motor activated.");
    }

    @Override
    public double calculateMileage() {
        return 25.0;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Vehicle: Hybrid Car");
        System.out.println("Combined mileage: " + calculateMileage()
                + " km/litre (illustrative)");
    }
}

public class Main4 {

    public static void controlVehicle(Vehicle vehicle) {

        vehicle.startEngine();

        System.out.println("Calculated mileage: "
                + vehicle.calculateMileage());

        vehicle.displayVehicleDetails();
        vehicle.serviceVehicle();

        System.out.println("----------------------------");
    }

    public static void main(String[] args) {
        Vehicle v1 = new PetrolCar();
        Vehicle v2 = new ElectricCar();
        Vehicle v3 = new HybridCar();

        System.out.println("VEHICLE CONTROL APPLICATION");
        System.out.println("============================");

        controlVehicle(v1);
        controlVehicle(v2);
        controlVehicle(v3);
    }
}
