import java.util.Scanner;
public class PrimeNumberSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter lower limit: ");
        int lower = sc.nextInt();
        System.out.print("Enter upper limit: ");
        int upper = sc.nextInt();
        for (int num = lower; num <= upper; num++) {
            if (num > 100) {
                break;
            }
            if (num < 2) {
                continue;
            }
            boolean isPrime = true;
            for (int i = 2; i <= num / 2; i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (!isPrime) {
                continue;
            }
            System.out.println(num);
        }
        sc.close();
    }
}
