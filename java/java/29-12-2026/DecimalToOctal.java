import java.util.Scanner;
class DecimalToOctal {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter decimal number: ");
    int n = sc.nextInt();
    int rem;
    String octal = "";
    while (n > 0) {
        rem = n % 8;
        octal = rem + octal;
        n = n / 8;
    }
    System.out.println("Octal number: " + octal);
}
}
