package exc;
import java.util.Scanner;
public class sumoddevendigit {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number:");
        int n=sc.nextInt();
        int digit=0, evendigit=0,odddigit=0;
         while(n!=0){
          digit=n%10;
          if(digit%2==0){
            evendigit+=digit;
          }
          else{
            odddigit+=digit;
          }
          
          n/=10;
         }
         System.out.println("Sum of odd digit:"+odddigit);
         System.out.println("Sum of even digit:"+evendigit);
        
      sc.close();
    }
    
}
