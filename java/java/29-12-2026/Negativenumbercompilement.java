import java.util.Scanner;
class Negativenumbercompilement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int result = ~n;
        System.out.println("Original number: " + n);
        System.out.println("1's Complement: " + result);
        sc.close();
    }
}
