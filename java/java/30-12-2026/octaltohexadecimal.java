import java.util.Scanner;

class octaltohexadecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an octal number: ");
        String octal = sc.next();
        int decimal = Integer.parseInt(octal, 8);
        String hexadecimal = Integer.toHexString(decimal);
        System.out.println("Hexadecimal: " + hexadecimal.toUpperCase());
        sc.close();
    }
}