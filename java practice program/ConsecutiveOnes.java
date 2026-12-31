
import java.util.Scanner;

public class ConsecutiveOnes {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a decimal number:");
        int n = sc.nextInt();

        String binary = "";

        if (n == 0) {
            binary = "0";
        }

        while (n > 0) {
            int rem = n % 2;
            binary = rem + binary;
            n = n / 2;
        }

        int count = 0;
        int max = 0;

        for (int i = 0; i < binary.length(); i++) {

            if (binary.charAt(i) == '1') {
                count++;

                if (count > max) {
                    max = count;
                }
            } else {
                count = 0;
            }
        }

        System.out.println("Binary equivalent = " + binary);
        System.out.println("Maximum consecutive 1s = " + max);

        sc.close();
    }
}
