
import java.util.Arrays;

public class C6
 {

    static boolean areSheetsEqual(Object[][] a, Object[][] b) {
        return Arrays.deepEquals(a, b);
    }

    static int sheetDigest(Object[][] grid) {
        return Arrays.deepHashCode(grid);
    }

    public static void main(String[] args) {

        Object[][] a = {
            {"Arun", 100, 85.5},
            {"Bala", 200, new Object[]{10, 20}}
        };

        Object[][] b = {
            {"Arun", 100, 85.5},
            {"Bala", 200, new Object[]{10, 20}}
        };

        System.out.println("Sheets Equal: " + areSheetsEqual(a, b));

        System.out.println("Digest A: " + sheetDigest(a));

        System.out.println("Digest B: " + sheetDigest(b));

        System.out.println("Digests Equal: " +
            (sheetDigest(a) == sheetDigest(b)));
    }
}
