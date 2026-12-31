import java.util.Scanner;

public class NumberPropertyAnalyzer {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int num = sc.nextInt();

        System.out.println("\n--- Number Property Analyzer ---");
        System.out.println("1. Positive or Negative");
        System.out.println("2. Even or Odd");
        System.out.println("3. Divisible by 5");
        System.out.println("4. Palindrome");
        System.out.println("Enter your choice:");

        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                if (num > 0) {
                    System.out.println("Positive number");
                } else if (num < 0) {
                    System.out.println("Negative number");
                } else {
                    System.out.println("Zero");
                }
                break;

            case 2:
                if (num % 2 == 0) {
                    System.out.println("Even number");
                } else {
                    System.out.println("Odd number");
                }
                break;

            case 3:
                if (num % 5 == 0) {
                    System.out.println("Divisible by 5");
                } else {
                    System.out.println("Not divisible by 5");
                }
                break;

            case 4:
                int original = num;
                int reverse = 0;

                int temp = Math.abs(num);

                while (temp > 0) {
                    int digit = temp % 10;
                    reverse = reverse * 10 + digit;
                    temp = temp / 10;
                }

                if (num >= 0 && original == reverse) {
                    System.out.println("Palindrome number");
                } else {
                    System.out.println("Not a palindrome number");
                }
                break;

            default:
                System.out.println("Invalid choice");
        }

        sc.close();
    }
}