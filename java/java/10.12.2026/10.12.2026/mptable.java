package exc;
import java.util.Scanner;
public class mptable {
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the table number:");
    int m=sc.nextInt();
    System.out.println("Table size:");
    int n=sc.nextInt();
    System.out.println("Multiplication Table:");
    for(int i=1;i<=n;i++){
        System.out.println(i+"*"+m+"="+i*m);
    }
    sc.close();

    }
    
}
