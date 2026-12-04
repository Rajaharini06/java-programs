class Printer {

    void print(int a) {
        System.out.println("Integer: " + a);
    }

    void print(String a) {
        System.out.println("String: " + a);
    }
}

class Main {
    public static void main(String[] args) {

        Printer p = new Printer();

        p.print(10);
        p.print("Hello");
    }
}