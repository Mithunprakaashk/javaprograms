package exc;
import java.util.Scanner;
public class bintodec {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number:");
        int n=sc.nextInt();
        int rem=0,p=1;
        int dec=0;
        while(n>0){
            rem=n%10;
            dec=dec+rem*p;
            p*=2;
            n/=10;
        }
        System.out.println("Decimal:"+dec);
         
      sc.close();
    }
    
}
