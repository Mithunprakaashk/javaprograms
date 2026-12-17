class Student {

    static int totalStudents = 0;

    int studentId;
    String name;

    Student(int studentId, String name) {
        this.studentId = studentId;
        this.name = name;

        totalStudents++;
    }

    static int getTotalStudents() {
        return totalStudents;
    }

    void displayDetails() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + name);
        System.out.println("-------------------------");
    }
}

public class StudentRegistrationSystem {

    public static void main(String[] args) {

        Student s1 = new Student(101, "Arun");
        Student s2 = new Student(102, "Priya");
        Student s3 = new Student(103, "Kumar");
        Student s4 = new Student(104, "Divya");

        s1.displayDetails();
        s2.displayDetails();
        s3.displayDetails();
        s4.displayDetails();

        System.out.println("Total Registered Students: "
                + Student.getTotalStudents());
    }
}