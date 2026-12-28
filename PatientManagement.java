
class Patient {
    private final int patientId;
    String name;

    Patient(int patientId, String name) {
        this.patientId = patientId;
        this.name = name;
    }

    void displayRecord() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + name);
    }

    double calculateCharge() {
        return 0;
    }
}

class Inpatient extends Patient {
    int days;
    double dailyCharge;

    Inpatient(int patientId, String name, int days, double dailyCharge) {
        super(patientId, name);
        this.days = days;
        this.dailyCharge = dailyCharge;
    }

    @Override
    double calculateCharge() {
        return days * dailyCharge;
    }

    @Override
    void displayRecord() {
        System.out.println("\n--- Inpatient Record ---");
        super.displayRecord();
        System.out.println("Number of Days: " + days);
        System.out.println("Treatment Charge: Rs." + calculateCharge());
    }
}

class Outpatient extends Patient {
    double consultationFee;
    double medicineCharge;

    Outpatient(int patientId, String name,
               double consultationFee, double medicineCharge) {
        super(patientId, name);
        this.consultationFee = consultationFee;
        this.medicineCharge = medicineCharge;
    }

    @Override
    double calculateCharge() {
        return consultationFee + medicineCharge;
    }

    @Override
    void displayRecord() {
        System.out.println("\n--- Outpatient Record ---");
        super.displayRecord();
        System.out.println("Consultation Fee: Rs." + consultationFee);
        System.out.println("Medicine Charge: Rs." + medicineCharge);
        System.out.println("Treatment Charge: Rs." + calculateCharge());
    }
}

public class PatientManagement {
    public static void main(String[] args) {

        Patient p1 = new Inpatient(101, "Arun", 5, 2000);
        Patient p2 = new Outpatient(102, "Priya", 500, 300);

        p1.displayRecord();
        p2.displayRecord();
    }
}
