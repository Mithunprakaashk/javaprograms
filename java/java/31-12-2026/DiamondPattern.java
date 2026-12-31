
import java.util.Scanner;

public class DiamondPattern {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= 2 * n - 1; j++) {
                if (j < n - i + 1 || j > n + i - 1) {
                    continue;
                }

                System.out.print("* ");
            }

            System.out.println();
        }
        for (int i = n - 1; i >= 1; i--) {

            for (int j = 1; j <= 2 * n - 1; j++) {
                if (j > n + i - 1) {
                    break;
                }
                if (j < n - i + 1) {
                    continue;
                }

                System.out.print("* ");
            }

            System.out.println();
        }

        sc.close();
    }
}
