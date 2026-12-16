package exc;
import java.util.Scanner;
public class gcd {
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the two number:");
    int m=sc.nextInt();
    int n=sc.nextInt();
    int gcd=0,lcm;
    
    for(int i=1;i<=m&&i<=n;i++){
        if(m%i==0 && n%i==0){
           gcd=i;
        }
        
    }
    lcm=(m*n)/gcd;
    System.out.println("The GCD is:"+gcd);
    System.out.println("The LCM is:"+lcm);


    sc.close();

    }
    
}
