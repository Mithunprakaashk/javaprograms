class Student {

    private int rollNo = 101;
    String name = "Ram";
    public double mark = 95.5;

    private void displayRollNo() {
        System.out.println("Roll No: " + rollNo);
    }

    void displayName() {
        System.out.println("Name: " + name);
    }

    public void displayMark() {
        System.out.println("Mark: " + mark);
    }

    public void showPrivate() {
        displayRollNo();
    }
}

class members {
    public static void main(String[] args) {

        Student s = new Student();

        s.showPrivate();
        s.displayName();
        s.displayMark();
    }
}