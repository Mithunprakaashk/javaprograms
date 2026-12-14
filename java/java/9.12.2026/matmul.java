import java.util.Scanner;
public class matmul {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int m1,n1,m2,n2;
        System.out.println("Enter row size of matrix1:");
        m1=sc.nextInt();
        System.out.println("Enter column size of matrix1:");
        n1=sc.nextInt();
        System.out.println("Enter row size of matrix2:");
        m2=sc.nextInt();
        System.out.println("Enter column size of matrix2:");
        n2=sc.nextInt();
        int[][] arr1=new int[m1][n1];
         int[][] arr2=new int[m2][n2];
         int[][] arr3=new int[m1][n2];

         
          System.out.println("Enter matrix1 elements:");
          for(int i=0;i<m1;i++){
            for(int j=0;j<n1;j++){
                arr1[i][j]=sc.nextInt();
            }
          }
          System.out.println("Enter matrix2 elements:");
          for(int i=0;i<m2;i++){
            for(int j=0;j<n2;j++){
                arr2[i][j]=sc.nextInt();
            }
          }
          System.out.println("Matrix1:");
          for(int i=0;i<m1;i++){
            for(int j=0;j<n1;j++){
                System.out.print(arr1[i][j]+" ");
            }
            System.out.println();
        }

        System.out.println("Matrix2:");
          for(int i=0;i<m2;i++){
            for(int j=0;j<n2;j++){
                System.out.print(arr2[i][j]+" ");
            }
            System.out.println();
        }

        if(n1!=m2){
            System.out.println("Matrix Multiplication is not Applicable !!!");

        }
        else{
            System.out.println("Multiplication of matrix:");
            for(int i=0;i<m1;i++){
                for(int j=0;j<n2;j++){
                    for(int k=0;k<n1;k++){

                    arr3[i][j]=arr3[i][j]+arr1[i][k]*arr2[k][j];
                }
            }
        }
         for(int i=0;i<m1;i++){
            for(int j=0;j<n2;j++){
                System.out.print(arr3[i][j]+" ");
            }
            System.out.println();
        }
    }

          
          sc.close();
    
}
    
}
