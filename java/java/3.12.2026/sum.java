import java.util.Scanner;
class add{
    int[]arr1=new int[5];
    Scanner sc=new Scanner(System.in);
    public void input(){
        System.out.println("Enter the values");
        for(int i=0;i<5;i++)
        {
           arr1[i]=sc.nextInt();
        }
        int total=0;
        for(int i=0;i<5;i++)
        {
            total+=arr1[i];
        }
        System.out.println("Sum of array is:"+total);
    }
}

public class sum {
    public static void main(String[] args){
        add obj=new add();
        obj.input();
    }
    
}
