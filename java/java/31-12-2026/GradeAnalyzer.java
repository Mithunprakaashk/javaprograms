import java.util.Scanner;
public class GradeAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter student's grade (A, B, C, D or F): ");
        char grade = sc.next().toUpperCase().charAt(0);
        switch (grade) {
            case 'A':
                System.out.println("Performance: Excellent");
                System.out.println("Remarks: Outstanding performance!");
                break;
            case 'B':
                System.out.println("Performance: Very Good");
                System.out.println("Remarks: Keep up the good work!");
                break;
            case 'C':
                System.out.println("Performance: Good");
                System.out.println("Remarks: Satisfactory performance.");
                break;
            case 'D':
                System.out.println("Performance: Average");
                System.out.println("Remarks: Work harder to improve.");
                break;
            case 'F':
                System.out.println("Performance: Fail");
                System.out.println("Remarks: Needs improvement. Try again!");
                break;
            default:
                System.out.println("Invalid grade entered!");
        }

        sc.close();
    }
}
