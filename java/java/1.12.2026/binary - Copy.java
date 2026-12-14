import java.util.Scanner;

class BinaryToOctal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first binary number: ");
        int a = sc.nextInt();

        System.out.print("Enter second binary number: ");
        int b = sc.nextInt();

        // Convert binary to decimal manually
        int dec1 = 0, dec2 = 0;
        int power = 1;

        while (a > 0) {
            int rem = a % 10;
            dec1 = dec1 + rem * power;
            power = power * 2;
            a = a / 10;
        }

        power = 1;

        while (b > 0) {
            int rem = b % 10;
            dec2 = dec2 + rem * power;
            power = power * 2;
            b = b / 10;
        }

        // Add both decimal values
        int sum = dec1 + dec2;

        // Convert decimal sum to octal manually
        int octal = 0;
        power = 1;

        while (sum > 0) {
            int rem = sum % 8;
            octal = octal + rem * power;
            power = power * 10;
            sum = sum / 8;
        }

        System.out.println("Octal Sum = " + octal);

        sc.close();
    }
}