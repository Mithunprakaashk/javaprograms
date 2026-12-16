package exc;
import java.util.Scanner;

public class Spiralarray {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int rows = 4;
        int cols = 4;

        int[][] arr = new int[rows][cols];

        System.out.println("Enter array elements:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        int[][] result = new int[rows][cols];

        int top = 0, bottom = rows - 1;
        int left = 0, right = cols - 1;

        int k = 0;
        int[] temp = new int[rows * cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                temp[k++] = arr[i][j];
            }
        }

        k = 0;

        while (top <= bottom && left <= right) {

            for (int j = left; j <= right; j++) {
                result[top][j] = temp[k++];
            }
            top++;

            for (int i = top; i <= bottom; i++) {
                result[i][right] = temp[k++];
            }
            right--;

            if (top <= bottom) {
                for (int j = right; j >= left; j--) {
                    result[bottom][j] = temp[k++];
                }
                bottom--;
            }

            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    result[i][left] = temp[k++];
                }
                left++;
            }
        }
        System.out.println("Spiral Array:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(result[i][j] + "\t");
            }
            System.out.println();
        }

        sc.close();
    }
}
