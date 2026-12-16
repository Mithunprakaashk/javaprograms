package exc;
import java.util.Scanner;
public class primerange {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the range of number:");
        int n=sc.nextInt();
        int count;
        System.out.println("The Prime Numbers Are:");
        System.out.print(1+" ");
        for(int i=1;i<=n;i++){
            count=0;
            for(int j=1;j<=i;j++){
                if(i%j==0){
               count++;
            }
            
        }
        if(count==2){
                System.out.print(i+" ");
            }

      
    }
    sc.close();
}
}