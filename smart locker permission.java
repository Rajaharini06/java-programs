
class Permissions {

    static int grant(int current, int flag) {
        return current | flag;
    }

    static int revoke(int current, int flag) {
        return current & ~flag;
    }

    static boolean has(int current, int flag) {
        return (current & flag) != 0;
    }

    static int toggle(int current, int flag) {
        return current ^ flag;
    }

    static String describe(int current) {
        String result = "";

        if (has(current, 1))
            result += "ENTER";

        if (has(current, 2))
            result += (result.isEmpty() ? "" : "|") + "LOCK";

        if (has(current, 4))
            result += (result.isEmpty() ? "" : "|") + "GUEST";

        if (has(current, 8))
            result += (result.isEmpty() ? "" : "|") + "FREEZE";

        return result.isEmpty() ? "NONE" : result;
    }

    public static void main(String[] args) {

        int p = 0;

        p = grant(p, 1);
        System.out.println(describe(p));

        p = grant(p, 4);
        System.out.println(describe(p));

        p = toggle(p, 2);
        System.out.println(describe(p));

        p = revoke(p, 1);
        System.out.println(describe(p));
    }
}
