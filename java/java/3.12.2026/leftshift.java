
import java.util.Scanner;

class turn{
    Scanner sc = new Scanner(System.in);

        int a[] = new int[5];

    void input(){

        System.out.println("Enter 5 values:");

        for(int i = 0; i < 5; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("Enter number of shifts:");
        int n = sc.nextInt();

        for(int j = 1; j <= n; j++) {

            int temp = a[0];

            for(int i = 0; i < 4; i++) {
                a[i] = a[i + 1];
            }

            a[4] = temp;
        }

        System.out.println("After left shift:");

        for(int i = 0; i < 5; i++) {
            System.out.print(a[i] + " ");
        }
    }
}

 class leftShift {
    public static void main(String args[]) {
     
        turn obj=new turn();
        obj.input();
        
    }
}
