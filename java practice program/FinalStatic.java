class FinalStatic {

    static String college = "ABC College";
    final int rollNo = 101;

    void display() {
        System.out.println("College: " + college);
        System.out.println("Roll Number: " + rollNo);
    }

    public static void main(String[] args) {
        FinalStatic obj = new FinalStatic();
        obj.display();
    }
}