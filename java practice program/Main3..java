
class Vehicle {
    String regNo, brand;
    double rent;

    Vehicle(String regNo, String brand, double rent) {
        System.out.println("Vehicle Constructor");
        this.regNo = regNo;
        this.brand = brand;
        this.rent = rent;
    }

    Vehicle() {
        this("Not Assigned", "Unknown", 0);
    }
}

class Car extends Vehicle {
    int seats;
    boolean ac;

    Car(String regNo, String brand, double rent, int seats, boolean ac) {
        super(regNo, brand, rent);
        System.out.println("Car Constructor");
        this.seats = seats;
        this.ac = ac;
    }

    Car() {
        this("Not Assigned", "Unknown", 0, 0, false);
    }

    Car(Car c) {
        this(c.regNo, c.brand, c.rent, c.seats, c.ac);
    }

    double calculateRent(int days) {
        double total = rent * days;
        if (ac)
            total += total * 0.10;
        return total;
    }
}

public class Main {
    public static void main(String[] args) {
        Car c1 = new Car("TN01", "Toyota", 1000, 5, true);
        Car c2 = new Car();
        Car c3 = new Car(c1);

        System.out.println("Total Rent: " + c1.calculateRent(3));
    }
}
