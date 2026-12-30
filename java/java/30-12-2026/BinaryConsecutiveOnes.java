import java.util.Scanner;
class BinaryConsecutiveOnes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a decimal number: ");
        int n = sc.nextInt();
        int temp = n;
        String binary = "";
        if (temp == 0) {
            binary = "0";
        }
        while (temp > 0) {
            int remainder = temp % 2;
            binary = remainder + binary;
            temp = temp / 2;
        }
        int count = 0;
        int max = 0;
        for (int i = 0; i < binary.length(); i++) {
            if (binary.charAt(i) == '1') {
                count++;
                if (count > max) {
                    max = count;
                }
            } else {
                count = 0;
            }
        }
        System.out.println("Binary number: " + binary);
        System.out.println("Maximum consecutive 1s: " + max);
        sc.close();
    }
}

