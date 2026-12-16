
import java.util.*;

public class C10 {

    static List<String> resetShiftRoster(String[] roster, String defaultRole) {

        Arrays.fill(roster, defaultRole);

        return Arrays.asList(roster);
    }

    public static void main(String[] args) {

        String[] roster = {"MANAGER", "WORKER", "SUPERVISOR"};

        List<String> list = resetShiftRoster(roster, "OPEN");

        System.out.println(list);

        list.set(1, "ADMIN");

        System.out.println("List: " + list);
        System.out.println("Array: " + Arrays.toString(roster));

        try {
            list.add("MANAGER");
        } catch (UnsupportedOperationException e) {
            System.out.println("Add operation not allowed");
        }
    }
}
