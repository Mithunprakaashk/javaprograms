package inheritance;


class Staff {
    int id;
    String name;
    double salary;

    Staff(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

class Doctor extends Staff {
    String specialization;

    Doctor(int id, String name, double salary,
           String specialization) {
        super(id, name, salary);
        this.specialization = specialization;
    }

    void display() {
        super.display();
        System.out.println("Specialization: " + specialization);
    }
}

class Nurse extends Staff {
    String shift;

    Nurse(int id, String name, double salary, String shift) {
        super(id, name, salary);
        this.shift = shift;
    }

    void display() {
        super.display();
        System.out.println("Shift: " + shift);
    }
}

public class Main8 {
    public static void main(String[] args) {
        Doctor d = new Doctor(101, "Arun", 50000, "Cardiology");
        Nurse n = new Nurse(102, "Priya", 25000, "Night");

        System.out.println("Doctor Details");
        d.display();

        System.out.println("\nNurse Details");
        n.display();
    }
}
