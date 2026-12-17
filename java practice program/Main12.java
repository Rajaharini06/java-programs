
class Employee {
    int id;
    String name;
    double salary;

    static int idCount = 1001;
    static int total = 0;

    Employee(String n, double s) {
        id = idCount++;
        name = n;
        salary = s;
        total++;
    }

    void display() {
        System.out.println(id + " " + name + " " + salary);
    }
}

public class Main12 {
    public static void main(String[] args) {

        Employee e1 = new Employee("Arun", 25000);
        Employee e2 = new Employee("Priya", 30000);
        Employee e3 = new Employee("Rahul", 35000);
        Employee e4 = new Employee("Divya", 40000);
        Employee e5 = new Employee("Kumar", 45000);

        e1.display();
        e2.display();
        e3.display();
        e4.display();
        e5.display();

        System.out.println("Total Employees: " + Employee.total);
    }
}
