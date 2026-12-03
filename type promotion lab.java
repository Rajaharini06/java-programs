
class TypePromotionLab {

    static void showType(Object o) {
        System.out.println("Type: " + o.getClass().getSimpleName());
    }

    public static void main(String[] args) {

        // 1. byte + byte yields int
        byte a = 10, b = 20;
        Object result1 = a + b;

        System.out.println("byte + byte = " + (a + b));
        showType(result1);

        // 2. char + int yields int
        char ch = 'A';
        int n = 5;
        Object result2 = ch + n;

        System.out.println("char + int = " + (ch + n));
        showType(result2);

        // 3. Compound assignment truncation
        int x = 10;
        x *= 2.5;

        System.out.println("x *= 2.5: " + x);
        showType(x);

        // 4. Integer division vs floating-point division
        int p = 5, q = 2;

        Object result3 = p / q;
        Object result4 = (double) p / q;

        System.out.println("Integer Division: " + (p / q));
        showType(result3);

        System.out.println("Floating Division: " + ((double) p / q));
        showType(result4);

        // 5. int to float precision loss
        int value = 16777217;
        float f = value;

        System.out.println("Original int: " + value);
        System.out.println("Converted float: " + f);
        showType(f);
    }
}
