
abstract class Patient {

    final int patientId;
    String name;
    Patient(int patientId, String name) {
        this.patientId = patientId;
        this.name = name;
    }
    abstract double calculateTreatmentCharge();
    void displayDetails() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + name);
        System.out.println("Treatment Charge: "
                           + calculateTreatmentCharge());
    }
}
class Inpatient extends Patient {

    double dailyCharge;
    int numberOfDays;
    double medicalCharge;

    Inpatient(int id, String name, double dailyCharge,
              int numberOfDays, double medicalCharge) {
        super(id, name);
        this.dailyCharge = dailyCharge;
        this.numberOfDays = numberOfDays;
        this.medicalCharge = medicalCharge;
    }
    @Override
    double calculateTreatmentCharge() {
        return (dailyCharge * numberOfDays) + medicalCharge;
    }
}
class Outpatient extends Patient {

    double consultationFee;
    double treatmentFee;

    Outpatient(int id, String name, double consultationFee,
               double treatmentFee) {
        super(id, name);
        this.consultationFee = consultationFee;
        this.treatmentFee = treatmentFee;
    }
    @Override
    double calculateTreatmentCharge() {
        return consultationFee + treatmentFee;
    }
}
public class HospitalPatientManagement{

    public static void main(String[] args) {
        Inpatient inpatient =
            new Inpatient(101, "John", 2000, 3, 1000);
        Outpatient outpatient =
            new Outpatient(102, "David", 500, 300);
        System.out.println("===== INPATIENT DETAILS =====");
        inpatient.displayDetails();
        System.out.println("\n===== OUTPATIENT DETAILS =====");
        outpatient.displayDetails();
    }
}

