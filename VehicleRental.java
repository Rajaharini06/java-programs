
abstract class Vehicle {

    final String registrationNumber;
    double rentalRate;

    Vehicle(String registrationNumber, double rentalRate) {
        this.registrationNumber = registrationNumber;
        this.rentalRate = rentalRate;
    }

    abstract double calculateRental(int days);

    void display() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Rental Rate: " + rentalRate);
    }
}

class Car extends Vehicle {

    Car(String registrationNumber, double rentalRate) {
        super(registrationNumber, rentalRate);
    }

    double calculateRental(int days) {
        return (rentalRate * days) + 500;
    }
}

class Bike extends Vehicle {

    Bike(String registrationNumber, double rentalRate) {
        super(registrationNumber, rentalRate);
    }

    double calculateRental(int days) {
        return rentalRate * days;
    }
}

class Main {

    public static void main(String[] args) {

        Car c = new Car("TN38AB1234", 2000);

        Bike b = new Bike("TN38CD5678", 500);

        System.out.println("CAR DETAILS");
        c.display();
        System.out.println("Rental Amount: " + c.calculateRental(3));

        System.out.println();

        System.out.println("BIKE DETAILS");
        b.display();
        System.out.println("Rental Amount: " + b.calculateRental(3));
    }
}
