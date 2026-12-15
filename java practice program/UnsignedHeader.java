
import java.util.Arrays;

public class UnsignedHeader {

    public static int compareUnsignedHeaders(byte[] left, byte[] right) {
        return Arrays.compareUnsigned(left, right);
    }

    public static void main(String[] args) {

        byte[] left = {(byte) 200};
        byte[] right1 = {(byte) 50};
        byte[] right2 = {(byte) 127};

        int result1 = compareUnsignedHeaders(left, right1);
        int result2 = compareUnsignedHeaders(left, right2);

        System.out.println("Comparison 200 and 50: " + result1);
        System.out.println("Comparison 200 and 127: " + result2);

        if (result1 > 0 && result2 > 0) {
            System.out.println("Both tests passed!");
        } else {
            System.out.println("Test failed!");
        }
    }
}
