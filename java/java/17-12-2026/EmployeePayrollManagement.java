
class Employee {

    static int nextEmployeeId = 1001;
    static int totalEmployees = 0;

    int employeeId;
    String name;
    double salary;

    Employee(String name, double salary) {
        this.employeeId = nextEmployeeId++;
        this.name = name;
        this.salary = salary;

        totalEmployees++;
    }

    void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("-------------------------");
    }

    static int getTotalEmployees() {
        return totalEmployees;
    }
}

public class EmployeePayrollManagement {

    public static void main(String[] args) {

        Employee e1 = new Employee("Arun", 25000);
        Employee e2 = new Employee("Priya", 30000);
        Employee e3 = new Employee("Kumar", 28000);
        Employee e4 = new Employee("Divya", 35000);
        Employee e5 = new Employee("Rahul", 40000);

        e1.displayDetails();
        e2.displayDetails();
        e3.displayDetails();
        e4.displayDetails();
        e5.displayDetails();

        System.out.println("Total Employees: "
                + Employee.getTotalEmployees());
    }
}
