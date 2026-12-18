
class ProductInventory {

    int productId;
    String name;
    double price;

    static double tax = 18.0;

    // Static block
    static {
        System.out.println("Inventory System Loaded!");
        System.out.println();
    }

    ProductInventory(int id, String name, double price) {
        productId = id;
        this.name = name;
        this.price = price;
    }

    void display() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + name);
        System.out.println("Price: " + price);
        System.out.println("Final Price: " + calculatePrice(price));
        System.out.println();
    }

    static void changeTax(double newTax) {
        tax = newTax;
    }

    static double calculatePrice(double price) {
        return price + (price * tax / 100);
    }

    public static void main(String[] args) {

        ProductInventory p1 =
            new ProductInventory(101, "Laptop", 50000);

        ProductInventory p2 =
            new ProductInventory(102, "Mobile", 20000);

        ProductInventory p3 =
            new ProductInventory(103, "Headphones", 5000);

        System.out.println("Tax: " + tax + "%");
        p1.display();
        p2.display();
        p3.display();

        // Change tax percentage
        changeTax(12);

        System.out.println("Updated Tax: " + tax + "%");

        p1.display();
        p2.display();
        p3.display();

        // Calculate without creating an object
        System.out.println("Final Price: " + calculatePrice(10000));
    }
}
 