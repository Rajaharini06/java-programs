import java.util.Scanner;

public class NumberSystemConverter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a decimal number: ");
        int num = sc.nextInt();

        System.out.println("1. Binary");
        System.out.println("2. Octal");
        System.out.println("3. Hexadecimal");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        int n = num;
        String result = "";
        int base = 0;

        switch(choice) {
            case 1:
                base = 2;
                break;

            case 2:
                base = 8;
                break;

            case 3:
                base = 16;
                break;

            default:
                System.out.println("Invalid choice");
                sc.close();
                return;
        }

        if(n == 0) {
            result = "0";
        }

        while(n > 0) {
            int remainder = n % base;

            if(remainder < 10) {
                result = remainder + result;
            } else {
                result = (char)(remainder + 55) + result;
            }

            n = n / base;
        }

        System.out.println("Converted number: " + result);

        sc.close();
    }
}