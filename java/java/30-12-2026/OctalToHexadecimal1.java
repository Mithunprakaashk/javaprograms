
import java.util.Scanner;

class OctalToHexadecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an octal number: ");
        int octal = sc.nextInt();
        int temp = octal;
        int decimal = 0;
        int base = 1;
        int valid = 1;
        if (octal < 0) {
            valid = 0;
        }
        while (temp > 0) {
            int digit = temp % 10;

            if (digit > 7) {
                valid = 0;
                break;
            }
            decimal = decimal + digit * base;
            base = base * 8;
            temp = temp / 10;
        }
        if (valid == 0) {
            System.out.println("Invalid Octal Number");
        } else {
            String hexadecimal = "";
            int remainder;
            if (decimal == 0) {
                hexadecimal = "0";
            }
            while (decimal > 0) {
                remainder = decimal % 16;
                if (remainder < 10) {
                    hexadecimal = remainder + hexadecimal;
                } else if (remainder == 10) {
                    hexadecimal = "A" + hexadecimal;
                } else if (remainder == 11) {
                    hexadecimal = "B" + hexadecimal;
                } else if (remainder == 12) {
                    hexadecimal = "C" + hexadecimal;
                } else if (remainder == 13) {
                    hexadecimal = "D" + hexadecimal;
                } else if (remainder == 14) {
                    hexadecimal = "E" + hexadecimal;
                } else {
                    hexadecimal = "F" + hexadecimal;
                }
                decimal = decimal / 16;
            }
            System.out.println("Hexadecimal: " + hexadecimal);
        }
        sc.close();
    }
}
