public class SpecialNumbers{
    public static void main(String[] args) {

        int count = 0;

        for (int i = 1; i <= 1000; i++) {

            int num = i;
            int sum = 0;

            // Calculate sum of digits
            while (num > 0) {
                sum = sum + num % 10;
                num = num / 10;
            }

            // Skip if sum of digits is not divisible by 5
            if (sum % 5 != 0) {
                continue;
            }

            System.out.println(i);
            count++;

            // Stop after finding first five numbers
            if (count == 5) {
                break;
            }
        }
    }
}
