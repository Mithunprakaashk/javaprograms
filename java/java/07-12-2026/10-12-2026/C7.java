
import java.util.Arrays;

public class C7 {

    static int compareUnsignedHeaders(byte[] left, byte[] right) {
        return Arrays.compareUnsigned(left, right);
    }

    public static void main(String[] args) {

        byte[] a = {(byte) 200};
        byte[] b = {(byte) 50};
        byte[] c = {(byte) 127};

        System.out.println(compareUnsignedHeaders(a, b));
        System.out.println(compareUnsignedHeaders(a, c));

        assert compareUnsignedHeaders(a, b) > 0;
        assert compareUnsignedHeaders(a, c) > 0;

        System.out.println("All assertions passed");
    }
}
