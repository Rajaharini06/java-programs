
class StaffMember {
    int id;
    String name;

    StaffMember(int id, String name) {
        this.id = id;
        this.name = name;
    }

    protected double calculateSalary() {
        return 0;
    }
}

class PermanentStaff extends StaffMember {
    double basic;

    PermanentStaff(int id, String name, double basic) {
        super(id, name);
        this.basic = basic;
    }

    public double calculateSalary() {
        return basic * 1.30;
    }
}

class ContractStaff extends StaffMember {
    int days;
    double wage;

    ContractStaff(int id, String name, int days, double wage) {
        super(id, name);
        this.days = days;
        this.wage = wage;
    }

    public double calculateSalary() {
        return days * wage;
    }
}

class InternStaff extends StaffMember {

    InternStaff(int id, String name) {
        super(id, name);
    }

    public double calculateSalary() {
        return 12000;
    }
}

public class SalaryTest {
    public static void main(String[] args) {

        StaffMember s;

        s = new PermanentStaff(101, "Arun", 30000);
        System.out.println("Permanent Salary: " + s.calculateSalary());

        s = new ContractStaff(102, "Ravi", 20, 500);
        System.out.println("Contract Salary: " + s.calculateSalary());

        s = new InternStaff(103, "Kumar");
        System.out.println("Intern Salary: " + s.calculateSalary());
    }
}
