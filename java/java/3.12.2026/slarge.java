import java.util.Scanner;
class find{
    int[]a=new int[5];
    
    Scanner sc=new Scanner(System.in);
    void input(){
        System.out.println("Enter the values:");
        for(int i=0;i<5;i++)
        {
            a[i]=sc.nextInt();
        }
        int large=a[0];
        int slarge=a[0];
        for(int i=0;i<5;i++){
          if(large<a[i]){
            slarge=large;
            large=a[i];
          }
        }
        
        for(int i=0;i<5;i++)
        {
            if(a[i]>slarge&&a[i]<large)
            {
                slarge=a[i];
            }
        }
        System.out.println("slarge:"+slarge);


    }
}

public class slarge {
    public static void main(String[] args){
      find obj=new find();
      obj.input();
    }
}
