package exc;
import java.util.Scanner;
public class dectobin {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number:");
        int n=sc.nextInt();
        int rem=0,p=1;
        int bin=0;
        while(n>0){
            rem=n%2;
            bin=bin+rem*p;
            p*=10;
            n/=2;
        }  
        System.out.println("Binary:"+bin);
         
      sc.close();
    }
    
}
