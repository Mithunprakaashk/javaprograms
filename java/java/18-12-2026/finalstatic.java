class finalstatic{

    String name;

    static final String COLLEGE = "HICET";

    finalstatic(String n) {
        name = n;
    }

    public static void main(String[] args) {

        finalstatic s1 = new finalstatic("Mithun");
        finalstatic s2 = new finalstatic("Arun");

        System.out.println(s1.name);
        System.out.println(s1.COLLEGE);

        System.out.println(s2.name);
        System.out.println(s2.COLLEGE);

    }
}