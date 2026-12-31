
import java.util.Scanner;

public class GradePerformanceAnalyzer {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter student grade (A, B, C, D or F):");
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
                System.out.println("Remarks: Improve your marks.");
                break;

            case 'D':
                System.out.println("Performance: Average");
                System.out.println("Remarks: Work harder.");
                break;

            case 'F':
                System.out.println("Performance: Fail");
                System.out.println("Remarks: Need more practice.");
                break;

            default:
                System.out.println("Invalid grade!");
        }

        sc.close();
    }
}
