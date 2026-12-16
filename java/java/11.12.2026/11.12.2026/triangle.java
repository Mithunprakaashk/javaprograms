package exc;
import java.util.Scanner;
public class triangle {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number:");
        int n=sc.nextInt();
        char a;
        for(int i=1;i<=n;i++){
            a='A';
            for(int j=1;j<=i;j++){
                System.out.print(a+" ");
                a++;
            }
            System.out.println();
        }

      sc.close();
    }
    
}
