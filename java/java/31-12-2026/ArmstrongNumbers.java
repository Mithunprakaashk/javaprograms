
public class ArmstrongNumbers {
    public static void main(String[] args) {

        int count = 0;

        for (int num = 1; num <= 10000; num++) {

            int temp = num;
            int digits = 0;
            int sum = 0;

            // Count the number of digits
            while (temp > 0) {
                digits++;
                temp = temp / 10;
            }

            temp = num;

            // Calculate sum of digits raised to power
            // equal to the number of digits
            while (temp > 0) {
                int digit = temp % 10;
                int power = 1;

                for (int i = 1; i <= digits; i++) {
                    power = power * digit;
                }

                sum = sum + power;
                temp = temp / 10;
            }

            // Skip non-Armstrong numbers
            if (sum != num) {
                continue;
            }

            System.out.println(num);
            count++;

            // Stop after finding the required numbers
            if (count == 10) {
                break;
            }
        }
    }
}
