
import java.util.Scanner;

class series {
    int x, n;

    series() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter x value: ");
        x = sc.nextInt();

        System.out.print("Enter n value: ");
        n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            int result = 1;

            for (int j = 1; j <= i; j++) {
                result = result * x;
            }

            System.out.print(result +" ");
        }
    }

    public static void main(String[] args) {
        series obj = new series();
    }
}
