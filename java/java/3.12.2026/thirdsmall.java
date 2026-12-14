import java.util.Scanner;
class find{
    int[]a=new int[5];
    
    Scanner sc=new Scanner(System.in);
    void input(){
        System.out.println("Enter the values array:");
        for(int i=0;i<5;i++)
        {
            a[i]=sc.nextInt();
        }
        int temp;
        for(int i=0;i<5;i++)
        {
            for(int j=i+1;j<5;j++)
            {
                if(a[i]>a[j])
                {
                   temp=a[i];
                   a[i]=a[j];
                   a[j]=temp;
                }
            }

        }
           System.out.println("The third smallest number is:"+a[2]);


    }
}

 class thirdsmall{
    public static void main(String[] args){
      find obj=new find();
      obj.input();
    }
}
