
import java.util.Scanner;

public class BinarySubtraction {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first binary number: ");
        String a = sc.nextLine();

        System.out.print("Enter second binary number: ");
        String b = sc.nextLine();

        int num1 = Integer.parseInt(a, 2);
        int num2 = Integer.parseInt(b, 2);

        int bits = Math.max(a.length(), b.length()) + 1;

        int mask = (1 << bits) - 1;

        int ones = (~num2) & mask;
        int twos = ones + 1;

        int result = (num1 + twos) & mask;

        System.out.println("2's complement: " +
            String.format("%" + bits + "s",
            Integer.toBinaryString(twos)).replace(' ', '0'));

        System.out.println("Subtraction result: " +
            Integer.toBinaryString(result));

        sc.close();
    }
}
