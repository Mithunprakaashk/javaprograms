
abstract class Device {
    private final String deviceId;
    Device(String deviceId) {
        this.deviceId = deviceId;
    }
    abstract void switchOn();
    void switchOff() {
        System.out.println("Device " + deviceId + " is switched OFF.");
    }
    void displayDeviceId() {
        System.out.println("Device ID: " + deviceId);
    }
}
class Light extends Device {

    Light(String id) {
        super(id);
    }

    @Override
    void switchOn() {
        displayDeviceId();
        System.out.println("Light is glowing.");
    }
}
class Fan extends Device {

    Fan(String id) {
        super(id);
    }

    @Override
    void switchOn() {
        displayDeviceId();
        System.out.println("Fan is rotating.");
    }
}
class AirConditioner extends Device {

    AirConditioner(String id) {
        super(id);
    }

    @Override
    void switchOn() {
        displayDeviceId();
        System.out.println("Air Conditioner is cooling.");
    }
}
public class SmartHomeAutomation {
    public static void main(String[] args) {

        Device d1 = new Light("L101");
        Device d2 = new Fan("F102");
        Device d3 = new AirConditioner("AC103");

        System.out.println("===== SMART HOME AUTOMATION =====");

        System.out.println("\n--- LIGHT ---");
        d1.switchOn();
        d1.switchOff();

        System.out.println("\n--- FAN ---");
        d2.switchOn();
        d2.switchOff();

        System.out.println("\n--- AIR CONDITIONER ---");
        d3.switchOn();
        d3.switchOff();
    }
}
