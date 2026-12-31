public class DivisibleNumber {
    public static void main(String[] args) {
        for (int i = 100; i <= 999; i++) {
            if (i % 7 != 0 || i % 11 != 0) {
                continue;
            }
            System.out.println("First three-digit number divisible by 7 and 11: " + i);
            break;
        }
    }
}
