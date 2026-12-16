
import java.util.Arrays;

public class C4 {

    static double[] computeDailyBalances(double initialCapital, double[] factors) {

        double[] balances = Arrays.stream(factors)
                .map(factor -> initialCapital * factor)
                .toArray();

        Arrays.parallelPrefix(balances, (a, b) -> a * b);

        Arrays.stream(balances)
                .forEach(value -> {
                    if (!Double.isFinite(value)) {
                        throw new ArithmeticException("Invalid balance");
                    }
                });

        return balances;
    }

    public static void main(String[] args) {

        double initialCapital = 1000;
        double[] factors = {1.01, 0.99, 1.02};

        double[] result = computeDailyBalances(initialCapital, factors);

        Arrays.stream(result)
                .forEach(value -> System.out.printf("%.3f%n", value));
    }
}
