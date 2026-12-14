import java.util.Scanner;

class Particle {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int total = 0;

        for (int i = 1; i <= n; i++) {

            int m = sc.nextInt();
            int v = sc.nextInt();

            total = total + (m * v);
        }

        System.out.println(total);
    }
}