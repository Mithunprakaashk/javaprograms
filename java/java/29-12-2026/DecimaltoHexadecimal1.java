import java.util.Scanner;
class DecimaltoHexadecimal1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter decimal number: ");
        int n = sc.nextInt();
        System.out.println(convert(n));
    }
    public static String convert(int n) {
        String b = "";
        int r;
        while (n > 0) {
            r = n % 16;
            if (r < 10) {
                b = r + b;
            }
            else {
                b = (char)(r - 10 + 'A') + b;
            }
            n = n / 16;
        }
        return b;
    }
}