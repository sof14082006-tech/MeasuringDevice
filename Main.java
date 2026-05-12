import java.util.Scanner;

enum DeviceStatus {
    ON,
    OFF,
    WORKING,
    BROKEN,
    SILENT_MODE
}

class MeasuringDevice {
    private String deviceName;
    private double weight;
    private double cost;
    private DeviceStatus status;

    public MeasuringDevice(String deviceName, double weight, double cost, DeviceStatus status) {
        this.deviceName = "Unknown";
        this.weight = 1.0;
        this.cost = 0.0;
        this.status = DeviceStatus.OFF;

        setDeviceName(deviceName);
        setWeight(weight);
        setCost(cost);
        setStatus(status);
    }

    public String getDeviceName() {
        return deviceName;
    }

    public boolean setDeviceName(String deviceName) {
        if (deviceName == null || deviceName.isEmpty()) {
            return false;
        }

        this.deviceName = deviceName;
        return true;
    }

    public double getWeight() {
        return weight;
    }

    public boolean setWeight(double weight) {
        if (weight <= 0) {
            return false;
        }

        this.weight = weight;
        return true;
    }

    public double getCost() {
        return cost;
    }

    public boolean setCost(double cost) {
        if (cost < 0) {
            return false;
        }

        this.cost = cost;
        return true;
    }

    public DeviceStatus getStatus() {
        return status;
    }

    public boolean setStatus(DeviceStatus status) {
        if (status == null) {
            return false;
        }

        this.status = status;
        return true;
    }

    public void turnOn() {
        status = DeviceStatus.ON;
    }

    public void turnOff() {
        status = DeviceStatus.OFF;
    }

    public void markAsWorking() {
        status = DeviceStatus.WORKING;
    }

    public void markAsBroken() {
        status = DeviceStatus.BROKEN;
    }

    public boolean isAvailableForUse() {
        return status == DeviceStatus.ON || status == DeviceStatus.WORKING;
    }

    @Override
    public String toString() {
        return "Device Name: " + deviceName +
                "\nWeight: " + weight +
                "\nCost: " + cost +
                "\nStatus: " + status +
                "\nAvailable for use: " + (isAvailableForUse() ? "Yes" : "No");
    }
}

public class Main {

    private static MeasuringDevice createDeviceFromInput(Scanner scanner) {
        System.out.print("Enter device name: ");
        String deviceName = scanner.nextLine();

        System.out.print("Enter weight: ");
        double weight = scanner.nextDouble();

        System.out.print("Enter cost: ");
        double cost = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Enter status (ON/OFF/WORKING/BROKEN/SILENT_MODE): ");
        String statusInput = scanner.nextLine().toUpperCase();

        DeviceStatus status = DeviceStatus.valueOf(statusInput);

        return new MeasuringDevice(deviceName, weight, cost, status);
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            MeasuringDevice device1 = createDeviceFromInput(scanner);
            MeasuringDevice device2 = new MeasuringDevice("Thermometer", 2.5, 300.0, DeviceStatus.WORKING);

            System.out.println("\nFirst device:");
            System.out.println(device1);

            System.out.println("\nSecond device:");
            System.out.println(device2);

            device1.turnOn();
            device2.markAsBroken();

            System.out.println("\nAfter changing status:");

            System.out.println("\nFirst device:");
            System.out.println(device1);

            System.out.println("\nSecond device:");
            System.out.println(device2);
        }
    }
}
