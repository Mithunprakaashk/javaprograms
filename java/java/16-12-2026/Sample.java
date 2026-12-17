class Sample {

    static int i;

    static {
        System.out.println("Inside the static");
    }

    public static void main(String[] args) {

        i += 1;

        System.out.println(i);
    }
}