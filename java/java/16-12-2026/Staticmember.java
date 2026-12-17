class Staticmember {

    static String college = "HICET";

    String name;

    Staticmember(String n) {
        name = n;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("College: " + college);
    }

    public static void main(String[] args) {

        Staticmember s1 = new Staticmember("Mithun");
        Staticmember s2 = new Staticmember("Arun");

        s1.display();
        s2.display();
    }
}