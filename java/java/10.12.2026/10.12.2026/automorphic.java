package exc;
import java.util.Scanner;
public class automorphic {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number:");
        int n=sc.nextInt();
        int temp=n,r,digit=0,rev=0;
         while(temp!=0){
          r=temp%10;
          rev=rev*10+r;
          digit++;
          temp/=10;
         }
        int rem1=0;
        int square=n*n;
        int dup=0;
        while(digit>0){
            rem1=square%10;
            dup=dup*10+rem1;
            digit--;
            square/=10;
        }

        if(dup==rev){
            System.out.println("Automorphic number");
        }
        else{
            System.out.println("Non Automorphic number");
        }

        

      sc.close();
    }
    
}
