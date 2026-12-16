package inheritance;

class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {
    int rollNo;
    String department;

    Student(String name, int age, int rollNo,
            String department) {

        super(name, age);

        this.rollNo = rollNo;
        this.department = department;
    }

    void display() {
        super.display();

        System.out.println("Roll Number: " + rollNo);
        System.out.println("Department: " + department);
    }
}

class GraduateStudent extends Student {
    double cgpa;
    String thesisTitle;

    GraduateStudent(String name, int age, int rollNo,
                    String department, double cgpa,
                    String thesisTitle) {

        super(name, age, rollNo, department);

        this.cgpa = cgpa;
        this.thesisTitle = thesisTitle;
    }

    void display() {
        super.display();

        System.out.println("CGPA: " + cgpa);
        System.out.println("Thesis: " + thesisTitle);

        if (cgpa >= 8.5) {
            System.out.println("Grade: Distinction");
        }
        else if (cgpa >= 7) {
            System.out.println("Grade: First Class");
        }
        else {
            System.out.println("Grade: Pass");
        }
    }
}

public class Main4 {
    public static void main(String[] args) {

        GraduateStudent s1 =
            new GraduateStudent("Arun", 21, 101,
                "CSE", 9.0, "AI Technology");

        GraduateStudent s2 =
            new GraduateStudent("Kumar", 22, 102,
                "IT", 7.5, "Cloud Computing");

        GraduateStudent s3 =
            new GraduateStudent("Ravi", 21, 103,
                "ECE", 6.5, "IoT System");

        System.out.println("Student 1");
        s1.display();

        System.out.println("\nStudent 2");
        s2.display();

        System.out.println("\nStudent 3");
        s3.display();
    }
}
