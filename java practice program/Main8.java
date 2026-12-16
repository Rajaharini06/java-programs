
class Staff {
    String name;
    double salary;

    Staff(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    double pay() {
        return salary;
    }
}

class Doctor extends Staff {
    double fee;
    int patients;

    Doctor(String name, double salary, double fee, int patients) {
        super(name, salary);
        this.fee = fee;
        this.patients = patients;
    }

    double pay() {
        return salary + fee * patients;
    }
}

class Nurse extends Staff {
    String shift;

    Nurse(String name, double salary, String shift) {
        super(name, salary);
        this.shift = shift;
    }

    double pay() {
        if (shift.equals("Night"))
            return salary + 2000;
        return salary;
    }
}

class Technician extends Staff {
    int certificates;

    Technician(String name, double salary, int certificates) {
        super(name, salary);
        this.certificates = certificates;
    }

    double pay() {
        return salary + certificates * 1000;
    }
}

public class Main8 {
    public static void main(String[] args) {

        Staff[] s = {
            new Doctor("Arun", 30000, 500, 10),
            new Nurse("Priya", 20000, "Night"),
            new Technician("Ram", 25000, 2)
        };

        for (Staff x : s) {
            System.out.println(x.name + " Salary: " + x.pay());
        }
    }
}
