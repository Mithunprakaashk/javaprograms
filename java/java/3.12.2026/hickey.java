import java.util.Scanner;

public class hickey {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        
        
        String arr=sc.nextLine();
        int a=0,valley=0;
        for(int i=0;i<arr.length();i++)
        {
            if(arr.charAt(i)=='U')
            {
                a++;
                if(a==0)
                {
                    valley++;
                }

            }
            else if(arr.charAt(i)=='D')
            {
                a--;
            }
        }
        System.out.println("result "+valley);
    }
}