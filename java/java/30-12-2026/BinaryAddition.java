
import java.util.Scanner;

class BinaryAddition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first binary number: ");
        int a = sc.nextInt();
        System.out.print("Enter second binary number: ");
        int b = sc.nextInt();
        int carry = 0;
        int sum = 0;
        int place = 1;
        while (a > 0 || b > 0 || carry > 0) {
            int r1 = a % 10;
            int r2 = b % 10;
            int total = r1 + r2 + carry;
            int bit = total % 2;
            carry = total / 2;
            sum = sum + bit * place;
            place = place * 10;
            a = a / 10;
            b = b / 10;
        }
        System.out.println("Binary Addition: " + sum);
        sc.close();
    }
}
