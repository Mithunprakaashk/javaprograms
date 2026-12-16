package exc;
import java.util.Scanner;
public class amstrong {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number:");
        int n=sc.nextInt();
        int temp=n;
        int tmp=n;
        int digit=0,rem;
        while(n!=0){
            rem=n%10;
            digit++;
            n/=10;
        }
        int max=0,total,rem2;
        while(temp!=0){
            total=1;
            rem2=temp%10;
            for(int i=0;i<digit;i++){
                  total*=rem2;
            }
            
            max+=total;
            temp/=10;
        }

        if(max==tmp){
            System.out.println("Amstrong Number");
        }
        else{
            System.out.println("Non Amstrong Number");
        }

      sc.close();
    }
    
}
