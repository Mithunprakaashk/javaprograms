import java.util.Scanner;
class BinaryEvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a decimal number: ");
        int n = sc.nextInt();
        int temp = n;
        int count = 0;
        String binary = "";
        if (temp == 0) {
            binary = "0";
        }
        while (temp > 0) {
            int remainder = temp % 2;
            if (remainder == 1) {
                count++;
            }
            binary = remainder + binary;
            temp = temp / 2;
        }
        System.out.println("Binary number: " + binary);
        if (count % 2 == 0) {
            System.out.println("Number of 1s is Even");
        } else {
            System.out.println("Number of 1s is Odd");
        }
        System.out.println("Total number of 1s: " + count);
        sc.close();
    }
}
