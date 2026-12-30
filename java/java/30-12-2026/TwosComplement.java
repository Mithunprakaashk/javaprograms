
import java.util.Scanner;

class TwosComplement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a binary number: ");
        String binary = sc.next();
        String ones = "";
        for (int i = 0; i < binary.length(); i++) {
            if (binary.charAt(i) == '0') {
                ones = ones + "1";
            } else {
                ones = ones + "0";
            }
        }
        String twos = "";
        int carry = 1;
        for (int i = ones.length() - 1; i >= 0; i--) {
            int bit = ones.charAt(i) - '0';
            int sum = bit + carry;
            twos = (sum % 2) + twos;
            carry = sum / 2;
        }
        System.out.println("1's Complement: " + ones);
        System.out.println("2's Complement: " + twos);
        String result = "";
        carry = 0;
        for (int i = binary.length() - 1; i >= 0; i--) {
            int a = binary.charAt(i) - '0';
            int b = twos.charAt(i) - '0';
            int sum = a + b + carry;
            result = (sum % 2) + result;
            carry = sum / 2;
        }
        System.out.println("Verification result: " + result);
        if (result.equals("0000") || result.matches("0+")) {
            System.out.println("Verification successful (ignoring final carry).");
        }
    }
}
