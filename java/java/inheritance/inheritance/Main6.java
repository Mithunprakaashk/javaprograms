package inheritance;


class University {
    String universityName;

    University(String universityName) {
        this.universityName = universityName;
    }

    void display() {
        System.out.println("University: " + universityName);
    }
}

class Department extends University {
    String departmentName;

    Department(String universityName, String departmentName) {
        super(universityName);
        this.departmentName = departmentName;
    }

    void display() {
        super.display();
        System.out.println("Department: " + departmentName);
    }
}

class Professor extends Department {
    String professorName;
    double salary;

    Professor(String universityName, String departmentName,
              String professorName, double salary) {
        super(universityName, departmentName);
        this.professorName = professorName;
        this.salary = salary;
    }

    void display() {
        super.display();
        System.out.println("Professor: " + professorName);
        System.out.println("Salary: " + salary);
    }
}

public class Main6 {
    public static void main(String[] args) {
        Professor p = new Professor(
            "Anna University", "CSE", "Arun", 50000
        );

        p.display();
    }
}
