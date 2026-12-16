
import java.util.Arrays;

public class C5 {

    static void initWorkerIds(String[] workerIds, String prefix) {

        if (workerIds.length >= 10000) {
            Arrays.parallelSetAll(workerIds,
                i -> prefix + String.format("%03d", i));
        } else {
            Arrays.setAll(workerIds,
                i -> prefix + String.format("%03d", i));
        }
    }

    public static void main(String[] args) {

        String[] workerIds = new String[5];

        initWorkerIds(workerIds, "worker-");

        Arrays.stream(workerIds).forEach(System.out::println);
    }
}
