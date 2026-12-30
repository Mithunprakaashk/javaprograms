import java.util.Scanner;
class DecimalToHexadecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter decimal number: ");
        int n = sc.nextInt();
        int rem;
        String hex = "";
        while (n > 0) {
            rem = n % 16;
            if (rem < 10) {
                hex = rem + hex;
            }
            else {
                hex = (char)(rem - 10 + 'A') + hex;
            }
            n = n / 16;
        }
        System.out.println("Hexadecimal number: " + hex);
    }
}