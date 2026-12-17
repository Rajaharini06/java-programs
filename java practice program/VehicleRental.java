
class VehicleRental {

    int registrationNumber;
    String vehicleType;

    static int totalVehicles = 0;

    VehicleRental(int number, String type) {
        registrationNumber = number;
        vehicleType = type;
        totalVehicles++;
    }

    void display() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println();
    }

    static void displayCount() {
        System.out.println("Total Vehicles: " + totalVehicles);
    }

    static void compareCategory(VehicleRental v1, VehicleRental v2) {
        if (v1.vehicleType.equals(v2.vehicleType)) {
            System.out.println("Both vehicles belong to the same category");
        } else {
            System.out.println("Both vehicles belong to different categories");
        }
    }

    public static void main(String[] args) {

        VehicleRental v1 = new VehicleRental(101, "Car");
        VehicleRental v2 = new VehicleRental(102, "Bike");
        VehicleRental v3 = new VehicleRental(103, "Car");

        v1.display();
        v2.display();
        v3.display();

        displayCount();

        compareCategory(v1, v3);
        compareCategory(v1, v2);
    }
}
