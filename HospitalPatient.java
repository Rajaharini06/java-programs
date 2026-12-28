
abstract class Patient {
    final int patientID;
    String name;

    Patient(int patientID, String name) {
        this.patientID = patientID;
        this.name = name;
    }

    abstract double calculateTreatmentCharge();

    void displayRecord() {
        System.out.println("Patient ID: " + patientID);
        System.out.println("Patient Name: " + name);
        System.out.println("Treatment Charge: " + calculateTreatmentCharge());
    }
}

class Inpatient extends Patient {
    int days;
    double roomCharge;
    double treatmentFee;

    Inpatient(int patientID, String name, int days,
              double roomCharge, double treatmentFee) {
        super(patientID, name);
        this.days = days;
        this.roomCharge = roomCharge;
        this.treatmentFee = treatmentFee;
    }

    double calculateTreatmentCharge() {
        return (days * roomCharge) + treatmentFee;
    }
}

class Outpatient extends Patient {
    double consultationFee;
    double medicineFee;

    Outpatient(int patientID, String name,
               double consultationFee, double medicineFee) {
        super(patientID, name);
        this.consultationFee = consultationFee;
        this.medicineFee = medicineFee;
    }

    double calculateTreatmentCharge() {
        return consultationFee + medicineFee;
    }
}

class HospitalPatientMain {
    public static void main(String[] args) {

        Inpatient p1 = new Inpatient(101, "Arun", 3, 1000, 2000);

        Outpatient p2 = new Outpatient(102, "Priya", 500, 300);

        System.out.println("INPATIENT RECORD");
        p1.displayRecord();

        System.out.println();

        System.out.println("OUTPATIENT RECORD");
        p2.displayRecord();
    }
}
