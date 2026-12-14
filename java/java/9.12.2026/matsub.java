import java.util.Scanner;
public class matsub {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the n value:");
        int n=sc.nextInt();
        int[][] arr1=new int[n][n];
         int[][] arr2=new int[n][n];
         int[][] arr3=new int[n][n];
          System.out.println("Enter Array1 elements:");
          for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                arr1[i][j]=sc.nextInt();
            }
          }
          System.out.println("Enter Array2 elements:");
          for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                arr2[i][j]=sc.nextInt();
            }
          }
          System.out.println("Subtraction of matrix:");
          for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                arr3[i][j]=arr1[i][j]-arr2[i][j];
            }
          }
          for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print(arr3[i][j]+" ");
            }
            System.out.println();
          }

          sc.close();
    }
    
}
