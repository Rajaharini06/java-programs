
class ShoppingCart {

    String customerName;
    int products = 0;

    static int totalProducts = 0;

    ShoppingCart(String name) {
        customerName = name;
    }

    void addProduct(int count) {
        products = products + count;
        totalProducts = totalProducts + count;
    }

    void display() {
        System.out.println("Customer Name: " + customerName);
        System.out.println("Products in Cart: " + products);
        System.out.println();
    }

    static void displayTotal() {
        System.out.println("Overall Products: " + totalProducts);
    }

    public static void main(String[] args) {

        ShoppingCart c1 = new ShoppingCart("Arun");
        ShoppingCart c2 = new ShoppingCart("Bala");
        ShoppingCart c3 = new ShoppingCart("Charan");

        c1.addProduct(3);
        c2.addProduct(5);
        c3.addProduct(2);

        c1.display();
        c2.display();
        c3.display();

        ShoppingCart.displayTotal();
    }
}
