
class BitwiseOperations {

  
    static void swap(int a, int b) {
        a = a ^ b;
        b = a ^ b;
        a = a ^ b;

        System.out.println("After Swap: a = " + a + ", b = " + b);
    }

    
    static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    
    static int countSetBits(int n) {
        int count = 0;

        while (n != 0) {
            n = n & (n - 1);
            count++;
        }

        return count;
    }

    
    static boolean isOdd(int n) {
        return (n & 1) == 1;
    }

    
    static int multiplyBy8(int n) {
        return n << 3;
    }

    static int divideBy4(int n) {
        return n >> 2;
    }

    public static void main(String[] args) {

        int a = 10, b = 20;
        swap(a, b);

        System.out.println("Power of Two: " + isPowerOfTwo(8));

        System.out.println("Set Bits: " + countSetBits(15));

        System.out.println("Is Odd: " + isOdd(7));

        System.out.println("Multiply by 8: " + multiplyBy8(5));

        System.out.println("Divide by 4: " + divideBy4(20));

        int n = -8;

        System.out.println("Right Shift (>>): " + (n >> 1));
        System.out.println("Unsigned Right Shift (>>>): " + (n >>> 1));
    }
}
