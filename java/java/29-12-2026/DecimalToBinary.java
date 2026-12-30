import java.util.Scanner;
class DecimalToBinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter decimal number: ");
        int n = sc.nextInt();
        int rem;
        String binary = "";
        while (n > 0) {
            rem = n % 2;
            binary = rem + binary;
            n = n / 2;
        }
        System.out.println("Binary number: " + binary);
    }
}