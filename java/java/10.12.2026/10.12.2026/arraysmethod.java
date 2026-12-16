package exc;
import java.util.Arrays;

public class arraysmethod {

    static boolean areSheetsEqual(Object[][] a, Object[][] b) {
        return Arrays.deepEquals(a, b);
    }

    static int sheetDigest(Object[][] grid) {
        return Arrays.deepHashCode(grid);
    }

    public static void main(String[] args) {

        Object[][] a = {
            {"Java", 100, 85.5},
            {100, "Python", new Object[]{10, 20}}
        };

        Object[][] b = {
            {"Java", 100, 85.5},
            {100, "Python", new Object[]{10, 20}}
        };

        System.out.println(areSheetsEqual(a, b));

        System.out.println(sheetDigest(a));
        System.out.println(sheetDigest(b));

        System.out.println(sheetDigest(a) == sheetDigest(b));
    }
}
