
import java.util.Arrays;

public class C3 {

    static int firstDiffIndex(byte[] primary, byte[] replica) {
        return Arrays.mismatch(primary, replica);
    }

    public static void main(String[] args) {

        byte[] primary = {10, 20, 30, 40, 50};
        byte[] replica = {10, 20, 35, 40, 50};

        System.out.println(firstDiffIndex(primary, replica));
    }
}
