
abstract class Employee {

    final int employeeId;
    String name;

    Employee(int employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
    }

    abstract double calculateSalary();
    void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: " + calculateSalary());
    }
}

class TeachingStaff extends Employee {

    double basicSalary;
    double teachingAllowance;

    TeachingStaff(int id, String name, double basicSalary,
                  double teachingAllowance) {
        super(id, name);
        this.basicSalary = basicSalary;
        this.teachingAllowance = teachingAllowance;
    }

    @Override
    double calculateSalary() {
        return basicSalary + teachingAllowance;
    }
}

class AdministrativeStaff extends Employee {

    double basicSalary;
    double adminAllowance;

    AdministrativeStaff(int id, String name, double basicSalary,
                        double adminAllowance) {
        super(id, name);
        this.basicSalary = basicSalary;
        this.adminAllowance = adminAllowance;
    }
    @Override
    double calculateSalary() {
        return basicSalary + adminAllowance;
    }
}

public class EmployeeSalary{
    public static void main(String[] args) {

        TeachingStaff teacher =
            new TeachingStaff(101, "John", 40000, 5000);

        AdministrativeStaff admin =
            new AdministrativeStaff(102, "David", 30000, 3000);

        System.out.println("TEACHING STAFF DETAILS");
        teacher.displayDetails();

        System.out.println("\nADMINISTRATIVE STAFF DETAILS");
        admin.displayDetails();
    }
}
