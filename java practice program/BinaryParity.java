
import java.util.Scanner;

public class BinaryParity {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a decimal number:");
        String input = sc.nextLine();

        int n = Integer.parseInt(input);

        String binary = "";
        int count = 0;

        if (n == 0) {
            binary = "0";
        }

        while (n > 0) {
            int rem = n % 2;
            binary = rem + binary;

            if (rem == 1) {
                count++;
            }

            n = n / 2;
        }

        System.out.println("Binary equivalent = " + binary);

        if (count % 2 == 0) {
            System.out.println("Number of 1s is Even");
        } else {
            System.out.println("Number of 1s is Odd");
        }

        sc.close();
    }
}
