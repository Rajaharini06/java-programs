
abstract class Employee {

    final int id;
    final String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    abstract double calculateSalary();

    void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: " + calculateSalary());
    }
}

class TeachingStaff extends Employee {

    double basicSalary;

    TeachingStaff(int id, String name, double basicSalary) {
        super(id, name);
        this.basicSalary = basicSalary;
    }

    double calculateSalary() {
        return basicSalary + 5000;
    }
}

class AdminStaff extends Employee {

    double basicSalary;

    AdminStaff(int id, String name, double basicSalary) {
        super(id, name);
        this.basicSalary = basicSalary;
    }

    double calculateSalary() {
        return basicSalary + 3000;
    }
}

class Main {
    public static void main(String[] args) {

        TeachingStaff t = new TeachingStaff(101, "Arun", 30000);

        AdminStaff a = new AdminStaff(102, "Priya", 20000);

        System.out.println("Teaching Staff Details");
        t.display();

        System.out.println();

        System.out.println("Administrative Staff Details");
        a.display();
    }
}
 
    

