
import java.util.Arrays;

public class GridIntegrity {

    public static boolean areSheetsEqual(Object[][] a, Object[][] b) {
        return Arrays.deepEquals(a, b);
    }

    public static int sheetDigest(Object[][] grid) {
        return Arrays.deepHashCode(grid);
    }

    public static void main(String[] args) {

        Object[][] a = {{"Hello", 10}, {20.5, new Object[]{"Java"}}};
        Object[][] b = {{"Hello", 10}, {20.5, new Object[]{"Java"}}};

        System.out.println(areSheetsEqual(a, b));
        System.out.println(sheetDigest(a) == sheetDigest(b));
    }
}
