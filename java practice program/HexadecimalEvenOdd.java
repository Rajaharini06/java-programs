
import java.util.Scanner;

public class HexadecimalEvenOdd {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a hexadecimal number:");
        String hex = sc.nextLine();

        char last = hex.charAt(hex.length() - 1);

        int digit;

        if (last >= '0' && last <= '9') {
            digit = last - '0';
        } else if (last >= 'A' && last <= 'F') {
            digit = last - 'A' + 10;
        } else {
            digit = last - 'a' + 10;
        }

        if (digit % 2 == 0) {
            System.out.println("The hexadecimal number is Even");
        } else {
            System.out.println("The hexadecimal number is Odd");
        }

        sc.close();
    }
}
