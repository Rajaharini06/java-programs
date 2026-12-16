
class Product {
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    double finalPrice() {
        return price;
    }
}

class ElectronicProduct extends Product {
    int warranty;
    String brand;

    ElectronicProduct(int id, String name, double price,
                      int warranty, String brand) {
        super(id, name, price);
        this.warranty = warranty;
        this.brand = brand;
    }

    double finalPrice() {
        return super.finalPrice() * 1.18;
    }
}

class Smartphone extends ElectronicProduct {
    int ram, storage, battery;
    double discount = 2000;

    Smartphone(int id, String name, double price, int warranty,
               String brand, int ram, int storage, int battery) {
        super(id, name, price, warranty, brand);
        this.ram = ram;
        this.storage = storage;
        this.battery = battery;
    }

    double finalPrice() {
        return super.finalPrice() - discount;
    }
}

public class Main5{
    public static void main(String[] args) {
        Smartphone s = new Smartphone(
            101, "Samsung", 30000, 12, "Samsung", 8, 128, 5000
        );

        System.out.println("Product: " + s.name);
        System.out.println("Final Price: " + s.finalPrice());
    }
}
