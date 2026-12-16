package exc;
import java.util.Scanner;
import java.util.Arrays;
public class linearsearch {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n=sc.nextInt();
        int[] a=new int[n];
        System.out.println("Enter the array values:");
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        Arrays.sort(a);
        System.out.println("Array is:");
        for(int i=0;i<n;i++){
            System.out.print(a[i]+" ");
        }
        System.out.println();
        int k;
        System.out.println("Enter element to search:");
        k=sc.nextInt();
        for(int i=0;i<n;i++){
            if(a[i]==k){
                System.out.println("Index:"+i);
            }
        }
       sc.close();
    }
}
