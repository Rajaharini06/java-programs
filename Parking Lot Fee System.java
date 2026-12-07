
class Vehicle {
    String plate;
    String type;
    String ownerName;

   
    Vehicle(String plate) {
        this(plate, "Car", "Unknown");
    }

    
    Vehicle(String plate, String type) {
        this(plate, type, "Unknown");
    }

  
    Vehicle(String plate, String type, String ownerName) {
        this.plate = plate;
        this.type = type;
        this.ownerName = ownerName;
    }

    
    Vehicle(Vehicle v) {
        this(v.plate, v.type, v.ownerName);
    }

    void display() {
        System.out.println(plate + " " + type + " " + ownerName);
    }
}

class ParkingTicket {

    static final int VALET = 1;
    static final int COVERED = 2;
    static final int EV_CHARGING = 4;

    
    double calculateFee(int hours, String type, int extras) {
        long minutes = (long) hours * 60;
        return calculateFee(minutes, type, extras);
    }

    
    double calculateFee(long minutes, String type, int extras) {

        
        double rate = type.equalsIgnoreCase("Bike") ? 20 :
                      type.equalsIgnoreCase("Car") ? 40 : 60;

        
        long hours = (minutes + 59) / 60;

        
        long fee = hours * (long)(rate * 100);

        
        if ((extras & VALET) != 0)
            fee += 1000;

        if ((extras & COVERED) != 0)
            fee += 500;

        if ((extras & EV_CHARGING) != 0)
            fee += 2000;

        return fee / 100.0;
    }

    
    double calculateFee(long entry, long exit,
                        String type, int extras) {
        long minutes = (exit - entry) / 60000;
        return calculateFee(minutes, type, extras);
    }

    
    double calculateFee(long minutes, String type,
                        int extras, String code) {

        double fee = calculateFee(minutes, type, extras);

        if (code.equals("SAVE10"))
            fee = Math.round(fee * 90) / 100.0;

        return fee;
    }
}

public class Main {
    public static void main(String[] args) {

        Vehicle v1 = new Vehicle("TN01AB1234");
        Vehicle v2 = new Vehicle("TN02CD2345", "Bike");
        Vehicle v3 = new Vehicle("TN03EF3456", "Car", "Arun");
        Vehicle v4 = new Vehicle("TN04GH4567", "Truck", "Ravi");
        Vehicle v5 = new Vehicle(v3);

        System.out.println("VEHICLE DETAILS");

        v1.display();
        v2.display();
        v3.display();
        v4.display();
        v5.display();

        ParkingTicket p = new ParkingTicket();

        System.out.println("\nPARKING FEES");

        System.out.println("2 Hours: Rs." +
            p.calculateFee(2, "Car", 0));

        System.out.println("90 Minutes: Rs." +
            p.calculateFee(90L, "Bike", ParkingTicket.VALET));

        System.out.println("3 Hours: Rs." +
            p.calculateFee(180000L, 12600000L,
            "Car", ParkingTicket.COVERED));

        System.out.println("5 Hours: Rs." +
            p.calculateFee(300L, "Truck", ParkingTicket.EV_CHARGING));

        System.out.println("4 Hours with Discount: Rs." +
            p.calculateFee(240L, "Car", 0, "SAVE10"));
    }
}
