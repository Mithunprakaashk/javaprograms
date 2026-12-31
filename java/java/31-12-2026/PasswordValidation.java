import java.util.Scanner;
public class PasswordValidation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String correctPassword = "java123";
        String password;
        boolean success = false;
        for (int i = 1; i <= 3; i++) {
            System.out.print("Enter password: ");
            password = sc.nextLine();
            if (password.equals(correctPassword)) {
                System.out.println("Password correct! Login successful.");
                success = true;
                break;
            } else {
                System.out.println("Incorrect password!");
                if (i < 3) {
                    System.out.println("Attempts remaining: " + (3 - i));
                }
            }
        }
        if (!success) {
            System.out.println("Maximum attempts reached. Program terminated.");
        }
        sc.close();
    }
}
