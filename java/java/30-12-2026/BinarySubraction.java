import java.util.Scanner;
class BinarySubtraction {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first binary number: ");
        String a = sc.next();
        System.out.print("Enter second binary number: ");
        String b = sc.next();
        int n = Math.max(a.length(), b.length()) + 1;
        while (a.length() < n)
            a = "0" + a;
        while (b.length() < n)
            b = "0" + b;
        String ones = "";
        for (int i = 0; i < n; i++) {
            ones += (b.charAt(i) == '0') ? "1" : "0";
        }
        String twos = "";
        int carry = 1;
        for (int i = n - 1; i >= 0; i--) {
            int sum = (ones.charAt(i) - '0') + carry;
            twos = (sum % 2) + twos;
            carry = sum / 2;
        }
        String result = "";
        carry = 0;
        for (int i = n - 1; i >= 0; i--) {
            int sum = (a.charAt(i) - '0') +
                      (twos.charAt(i) - '0') + carry;
            result = (sum % 2) + result;
            carry = sum / 2;
        }
        if (carry == 1) {
            result = result.substring(1);
            System.out.println("Result: " + result);
        } else {
            System.out.println("Negative result (2's complement): " + result);
        }
        sc.close();
    }
}
