
import java.util.Scanner;

public class spiral {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[][]arr=new int[n][n];
        int[][]arr2=new int[n][n];
        int[][]arr3=new int[n][n];
        System.out.println("Enter the elements:");
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        System.out.println("Original Array:");
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                arr2[i][j]=arr[j][i];

            }
        }
        
        System.out.println("90 Degree rotation:");
        
        for(int i=0;i<n;i++){
            int k=0;
            for(int j=2;j>=0;j--){
             arr3[i][k]=arr2[i][j];
             k++;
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
