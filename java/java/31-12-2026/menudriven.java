import java.util.Scanner;
class menudriven{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a decimal number: ");
        int n = sc.nextInt();
        System.out.println("1. Binary");
        System.out.println("2. Octal");
        System.out.println("3. Hexadecimal");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        int temp = n;
        String result = "";
        switch(choice) {
            case 1:
                while(temp > 0) {
                    int r = temp % 2;
                    result = r + result;
                    temp = temp / 2;
                }
                System.out.println("Binary: " + result);
                break;
            case 2:
                while(temp > 0) {
                    int r = temp % 8;
                    result = r + result;
                    temp = temp / 8;
                }
                System.out.println("Octal: " + result);
                break;
            case 3:
                char hex[] = "0123456789ABCDEF".toCharArray();
                while(temp > 0) {
                    int r = temp % 16;
                    result = hex[r] + result;
                    temp = temp / 16;
                }
                System.out.println("Hexadecimal: " + result);
                break;
            default:
                System.out.println("Invalid choice");
        }
        sc.close();
    }
}