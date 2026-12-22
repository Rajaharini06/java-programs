
abstract class Device {
    private final int deviceId;

    Device(int deviceId) {
        this.deviceId = deviceId;
    }

    // Common device identification
    void displayDeviceId() {
        System.out.println("Device ID: " + deviceId);
    }

    // Common ON and OFF operations
    abstract void switchOn();

    abstract void switchOff();
}

// Light Device
class Light extends Device {

    Light(int id) {
        super(id);
    }

    @Override
    void switchOn() {
        System.out.println("Light is switched ON");
        System.out.println("Light is glowing");
    }

    @Override
    void switchOff() {
        System.out.println("Light is switched OFF");
    }
}

// Fan Device
class Fan extends Device {

    Fan(int id) {
        super(id);
    }

    @Override
    void switchOn() {
        System.out.println("Fan is switched ON");
        System.out.println("Fan is rotating");
    }

    @Override
    void switchOff() {
        System.out.println("Fan is switched OFF");
    }
}

// Air Conditioner Device
class AirConditioner extends Device {

    AirConditioner(int id) {
        super(id);
    }

    @Override
    void switchOn() {
        System.out.println("Air Conditioner is switched ON");
        System.out.println("Cooling process started");
    }

    @Override
    void switchOff() {
        System.out.println("Air Conditioner is switched OFF");
    }
}

// Main Class
public class SmartHomeAutomation {
    public static void main(String[] args) {

        Device d1 = new Light(101);
        Device d2 = new Fan(102);
        Device d3 = new AirConditioner(103);

        System.out.println("=== LIGHT ===");
        d1.displayDeviceId();
        d1.switchOn();
        d1.switchOff();

        System.out.println("\n=== FAN ===");
        d2.displayDeviceId();
        d2.switchOn();
        d2.switchOff();

        System.out.println("\n=== AIR CONDITIONER ===");
        d3.displayDeviceId();
        d3.switchOn();
        d3.switchOff();
    }
}
