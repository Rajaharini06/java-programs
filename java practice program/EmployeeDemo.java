
class Staff {
    int id;
    String name;
    double salary;

    static int nextId = 1001;
    static int count = 0;

    Staff(String n, double s) {
        id = nextId++;
        name = n;
        salary = s;
        count++;
    }

    void display() {
        System.out.println(id + " " + name + " " + salary);
    }
}

public class EmployeeDemo {
    public static void main(String[] args) {

        Staff s1 = new Staff("Arun", 25000);
        Staff s2 = new Staff("Priya", 30000);
        Staff s3 = new Staff("Rahul", 35000);
        Staff s4 = new Staff("Divya", 40000);
        Staff s5 = new Staff("Kumar", 45000);

        s1.display();
        s2.display();
        s3.display();
        s4.display();
        s5.display();

        System.out.println("Total Employees: " + Staff.count);
    }
}
