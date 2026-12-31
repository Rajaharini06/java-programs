
import java.util.Scanner;

public class BinaryOverflow {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first binary number:");
        String a = sc.nextLine();

        System.out.println("Enter second binary number:");
        String b = sc.nextLine();

        System.out.println("Enter fixed bit size:");
        int bits = sc.nextInt();

        int carry = 0;
        String result = "";

        int i = a.length() - 1;
        int j = b.length() - 1;

        while (i >= 0 || j >= 0) {

            int sum = carry;

            if (i >= 0) {
                sum += a.charAt(i) - '0';
                i--;
            }

            if (j >= 0) {
                sum += b.charAt(j) - '0';
                j--;
            }

            result = (sum % 2) + result;
            carry = sum / 2;
        }

        if (result.length() > bits) {
            System.out.println("Overflow occurred!");
            result = result.substring(result.length() - bits);
        } else {
            System.out.println("No Overflow occurred!");
        }

        while (result.length() < bits) {
            result = "0" + result;
        }

        System.out.println("Binary Addition = " + result);

        sc.close();
    }
}
