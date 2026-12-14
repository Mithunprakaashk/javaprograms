import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        int count = 0;

        for (int i = 1; i < n; i++) {

            int temp = i;
            int ones = 0;

            while (temp > 0) {
                if (temp % 2 == 1) {
                    ones++;
                }

                temp = temp / 2;
            }

            if (ones == k) {
                count++;
            }
        }

        System.out.println(count);
    }
}