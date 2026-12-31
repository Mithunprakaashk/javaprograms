
public class NumberCombination {
    public static void main(String[] args) {

        int count = 0;

        for (int i = 1; i <= 5; i++) {

            for (int j = 1; j <= 5; j++) {

                for (int k = 1; k <= 5; k++) {

                    // Skip repeated digits
                    if (i == j || j == k || i == k) {
                        continue;
                    }

                    // Skip combinations with even sum
                    if ((i + j + k) % 2 == 0) {
                        continue;
                    }

                    int number = i * 100 + j * 10 + k;

                    System.out.println(number);
                    count++;

                    // Stop after 10 valid combinations
                    if (count == 10) {
                        break;
                    }
                }

                if (count == 10) {
                    break;
                }
            }

            if (count == 10) {
                break;
            }
        }
    }
}
