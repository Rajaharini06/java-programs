
public class octaltohexadecimal {
    public static void main(String[] args) {

        int n = 26;
        int r;

        String sub[] = {
            "000", "001", "010", "011",
            "100", "101", "110", "111"
        };

        String bin = "";

        // Octal to Binary
        while (n > 0) {
            r = n % 10;
            bin = sub[r] + bin;
            n = n / 10;
        }

        System.out.println("Binary: " + bin);

        // Add zeros to make groups of 4
        while (bin.length() % 4 != 0) {
            bin = "0" + bin;
        }

        String hex = "";

        // Binary to Hexadecimal
        for (int i = 0; i < bin.length(); i += 4) {

            String group = bin.substring(i, i + 4);

            int value = Integer.parseInt(group, 2);

            if (value < 10) {
                hex = hex + value;
            } else {
                hex = hex + (char)(value + 55);
            }
        }

        System.out.println("Hexadecimal: " + hex);
    }
}
