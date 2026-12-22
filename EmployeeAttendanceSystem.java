
abstract class Employee {
    private final String policyCode;
    int employeeId;
    String employeeName;
    int presentDays;
    int absentDays;
    double monthlySalary;

    Employee(String policyCode, int employeeId,
             String employeeName, int presentDays,
             int absentDays, double monthlySalary) {

        this.policyCode = policyCode;
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.presentDays = presentDays;
        this.absentDays = absentDays;
        this.monthlySalary = monthlySalary;
    }

    // Common attendance recording
    void recordAttendance() {
        System.out.println("Present Days: " + presentDays);
        System.out.println("Absent Days: " + absentDays);
    }

    // Common attendance report
    void generateReport() {
        System.out.println("Policy Code: " + policyCode);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Monthly Salary: Rs." + monthlySalary);
        recordAttendance();
    }

    // Different deduction calculation
    abstract double calculateDeduction();
}

// Permanent Employee
class PermanentEmployee extends Employee {

    PermanentEmployee(String policyCode, int id, String name,
                      int present, int absent, double salary) {
        super(policyCode, id, name, present, absent, salary);
    }

    @Override
    double calculateDeduction() {
        double dailySalary = monthlySalary / 30;
        return absentDays * dailySalary;
    }
}

// Contract Employee
class ContractEmployee extends Employee {

    ContractEmployee(String policyCode, int id, String name,
                     int present, int absent, double salary) {
        super(policyCode, id, name, present, absent, salary);
    }

    @Override
    double calculateDeduction() {
        double dailySalary = monthlySalary / 26;
        return absentDays * dailySalary;
    }
}

// Main Class
public class EmployeeAttendanceSystem {

    public static void main(String[] args) {

        Employee e1 = new PermanentEmployee(
            "POL101", 101, "Arun", 25, 5, 30000
        );

        Employee e2 = new ContractEmployee(
            "POL102", 102, "Priya", 24, 2, 26000
        );

        System.out.println("=== PERMANENT EMPLOYEE ===");
        e1.generateReport();
        System.out.println("Salary Deduction: Rs."
                + e1.calculateDeduction());
        System.out.println("Final Salary: Rs."
                + (e1.monthlySalary - e1.calculateDeduction()));

        System.out.println("\n=== CONTRACT EMPLOYEE ===");
        e2.generateReport();
        System.out.println("Salary Deduction: Rs."
                + e2.calculateDeduction());
        System.out.println("Final Salary: Rs."
                + (e2.monthlySalary - e2.calculateDeduction()));
    }
}
