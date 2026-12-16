package exc;
import java.util.Scanner;
public class strong {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number:");
        int n=sc.nextInt();
        int temp=n;
        int total=0;
        int rem,fact;
        while(n!=0){
            fact=1;
            rem=n%10;
            for(int i=1;i<=rem;i++){
                fact*=i;
            }
            total+=fact;
            n/=10;
        }

        if(temp==total){
            System.out.println("Strong Number");
        }
        else{
            System.out.println("Non Strong Number");
        }
        

      sc.close();
    }
    
}
