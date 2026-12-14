
import java.util.Scanner;

class SpiralArray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int rows = 4;
        int cols = 4;

        int[][] arr = new int[rows][cols];

        System.out.println("Enter array elements:");

        // Getting input
        for(int i = 0; i < rows; i++) {
            for(int j = 0; j < cols; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        int top = 0;
        int bottom = rows - 1;
        int left = 0;
        int right = cols - 1;

        while(top <= bottom && left <= right) {

            // 1. Left to Right
            for(int j = left; j <= right; j++) {
                System.out.print(arr[top][j] + " ");
            }
            top++;

            // 2. Top to Bottom
            for(int i = top; i <= bottom; i++) {
                System.out.print(arr[i][right] + " ");
            }
            right--;

            // 3. Right to Left
            if(top <= bottom) {
                for(int j = right; j >= left; j--) {
                    System.out.print(arr[bottom][j] + " ");
                }
                bottom--;
            }

            // 4. Bottom to Top
            if(left <= right) {
                for(int i = bottom; i >= top; i--) {
                    System.out.print(arr[i][left] + " ");
                }
                left++;
            }
        }

        sc.close();
    }
}

