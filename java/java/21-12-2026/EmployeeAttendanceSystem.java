
abstract class Employee {
    private String employeeId;
    private final String attendancePolicyCode;
    private int presentDays;
    private int absentDays;
    Employee(String employeeId, String attendancePolicyCode) {
        this.employeeId = employeeId;
        this.attendancePolicyCode = attendancePolicyCode;
        this.presentDays = 0;
        this.absentDays = 0;
    }
    void recordAttendance(boolean isPresent) {
        if (isPresent) {
            presentDays++;
            System.out.println("Attendance marked: Present");
        } else {
            absentDays++;
            System.out.println("Attendance marked: Absent");
        }
    }


    abstract double calculateDeduction();
    void generateReport() {
        System.out.println("\n===== ATTENDANCE REPORT =====");
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Attendance Policy Code: " + attendancePolicyCode);
        System.out.println("Present Days: " + presentDays);
        System.out.println("Absent Days: " + absentDays);
        System.out.println("Salary Deduction: " + calculateDeduction());
    }

    int getAbsentDays() {
        return absentDays;
    }
}

class PermanentEmployee extends Employee {
    private double dailySalary;

    PermanentEmployee(String id, String policyCode, double dailySalary) {
        super(id, policyCode);
        this.dailySalary = dailySalary;
    }

    @Override
    double calculateDeduction() {
        return getAbsentDays() * dailySalary;
    }
}
class ContractEmployee extends Employee {
    private double hourlyRate;
    private int workingHoursPerDay;

    ContractEmployee(String id, String policyCode,
                     double hourlyRate, int workingHoursPerDay) {
        super(id, policyCode);
        this.hourlyRate = hourlyRate;
        this.workingHoursPerDay = workingHoursPerDay;
    }

    @Override
    double calculateDeduction() {
        return getAbsentDays() * hourlyRate * workingHoursPerDay;
    }
}

public class EmployeeAttendanceSystem {
    public static void main(String[] args) {

        Employee e1 = new PermanentEmployee("EMP101", "POL001", 1000);
        Employee e2 = new ContractEmployee("EMP102", "POL002", 100, 8);

        System.out.println("===== PERMANENT EMPLOYEE =====");

        e1.recordAttendance(true);
        e1.recordAttendance(false);
        e1.recordAttendance(true);
        e1.generateReport();

        System.out.println("\n===== CONTRACT EMPLOYEE =====");

        e2.recordAttendance(true);
        e2.recordAttendance(false);
        e2.recordAttendance(false);
        e2.generateReport();
    }
}
