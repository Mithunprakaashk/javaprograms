
import java.util.Scanner;

class Monitor {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int previous = sc.nextInt();

        int count = 0;

        for(int i = 1; i < n; i++) {

            int rank = sc.nextInt();

            if(rank < previous) {

                count++;

                previous = rank;
            }
        }

        System.out.println(count);

        sc.close();
    }
}
