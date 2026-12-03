
import java.util.Arrays;

class Booking {

    String guestName;
    int roomNumber;
    private String[] services;

    // Constructor with defensive copy
    Booking(String guestName, int roomNumber, String[] services) {
        this.guestName = guestName;
        this.roomNumber = roomNumber;
        this.services = services.clone();
    }

    // Getter returns a copy
    String[] getServices() {
        return services.clone();
    }

    // Copy constructor
    Booking(Booking b) {
        this(b.guestName, b.roomNumber, b.services);
    }

    // Display method
    void display() {
        System.out.println("Guest Name: " + guestName);
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Services: " + Arrays.toString(services));
        System.out.println();
    }

    public static void main(String[] args) {

        String[] originalServices = {"Spa", "Breakfast"};

        Booking b1 = new Booking("Arun", 101, originalServices);

        System.out.println("Original Booking:");
        b1.display();

        // Trying to modify original array
        originalServices[0] = "Gym";

        System.out.println("After modifying original array:");
        b1.display();

        // Trying to modify getter result
        String[] copiedServices = b1.getServices();
        copiedServices[1] = "Swimming";

        System.out.println("After modifying getter array:");
        b1.display();

        // Copy constructor
        Booking b2 = new Booking(b1);

        System.out.println("Copied Booking:");
        b2.display();
    }
}
