
class ElectricityBilling {

    int consumerNumber;
    int units;

    static double rate = 5.50;

    ElectricityBilling(int number, int units) {
        consumerNumber = number;
        this.units = units;
    }

    void displayBill() {
        System.out.println("Consumer Number: " + consumerNumber);
        System.out.println("Units Consumed: " + units);
        System.out.println("Bill Amount: Rs. " + (units * rate));
        System.out.println();
    }

    static void changeRate(double newRate) {
        rate = newRate;
    }

    static void calculateBill(int units) {
        System.out.println("Bill Amount: Rs. " + (units * rate));
    }

    public static void main(String[] args) {

        ElectricityBilling c1 = new ElectricityBilling(101, 100);
        ElectricityBilling c2 = new ElectricityBilling(102, 200);
        ElectricityBilling c3 = new ElectricityBilling(103, 150);

        System.out.println("Old Electricity Rate: " + rate);

        c1.displayBill();
        c2.displayBill();
        c3.displayBill();

        // Changing electricity rate
        changeRate(6.50);

        System.out.println("Updated Electricity Rate: " + rate);

        c1.displayBill();
        c2.displayBill();
        c3.displayBill();

        // Calculate bill without object
        calculateBill(250);
    }
}
