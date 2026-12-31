
import java.util.Scanner;

public class PatternGenerator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice, n;

        while (true) {

            System.out.println("\n--- PATTERN GENERATOR ---");
            System.out.println("1. Right-angled Triangle");
            System.out.println("2. Inverted Right-angled Triangle");
            System.out.println("3. Hollow Square");
            System.out.println("4. Number Pyramid");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            if (choice == 5) {
                System.out.println("Exiting program...");
                break;
            }

            System.out.print("Enter number of rows/size: ");
            n = sc.nextInt();

            switch (choice) {

                case 1:
                    // Right-angled triangle
                    for (int i = 1; i <= n; i++) {
                        for (int j = 1; j <= i; j++) {
                            System.out.print("* ");
                        }
                        System.out.println();
                    }
                    break;

                case 2:
                    // Inverted right-angled triangle
                    for (int i = n; i >= 1; i--) {
                        for (int j = 1; j <= i; j++) {
                            System.out.print("* ");
                        }
                        System.out.println();
                    }
                    break;

                case 3:
                    // Hollow square
                    for (int i = 1; i <= n; i++) {
                        for (int j = 1; j <= n; j++) {

                            if (i == 1 || i == n ||
                                j == 1 || j == n) {
                                System.out.print("* ");
                            } else {
                                System.out.print("  ");
                            }
                        }
                        System.out.println();
                    }
                    break;

                case 4:
                    // Number pyramid
                    for (int i = 1; i <= n; i++) {

                        for (int j = 1; j <= n - i; j++) {
                            System.out.print(" ");
                        }

                        for (int j = 1; j <= i; j++) {
                            System.out.print(j);
                        }

                        for (int j = i - 1; j >= 1; j--) {
                            System.out.print(j);
                        }

                        System.out.println();
                    }
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }
}
