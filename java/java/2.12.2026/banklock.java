
class banklock {

    static final int ENTER = 1;
    static final int LOCK = 2;
    static final int GUEST = 4;
    static final int FREEZE = 8;

    // Add permission
    static int grant(int current, int flag) {
        return current | flag;
    }

    // Remove permission
    static int revoke(int current, int flag) {
        return current & ~flag;
    }

    // Check permission
    static boolean has(int current, int flag) {
        return (current & flag) != 0;
    }

    // Change permission
    static int toggle(int current, int flag) {
        return current ^ flag;
    }

    // Display permissions
    static String describe(int current) {

        String result = "";

        if (has(current, ENTER))
            result += "ENTER|";

        if (has(current, LOCK))
            result += "LOCK|";

        if (has(current, GUEST))
            result += "GUEST|";

        if (has(current, FREEZE))
            result += "FREEZE|";

        if (result.equals(""))
            return "NONE";

        return result.substring(0, result.length() - 1);
    }

    public static void main(String[] args) {

        int current = 0;

        current = grant(current, ENTER);
        System.out.println(describe(current));

        current = grant(current, GUEST);
        System.out.println(describe(current));

        current = toggle(current, LOCK);
        System.out.println(describe(current));

        current = revoke(current, ENTER);
        System.out.println(describe(current));
    }
}
