import java.util.Scanner;
class WorkingHours {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter day number (1-7): ");
        int day = sc.nextInt();
        switch(day) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                System.out.println("Working hours: 9 hours");
                break;
            case 6:
                System.out.println("Working hours: 5 hours");
                break;
            case 7:
                System.out.println("Sunday is a holiday");
                break;
            default:
                System.out.println("Invalid day number");
        }
        sc.close();
    }
}
