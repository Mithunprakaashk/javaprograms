import java.util.Scanner;
 class r1{
        int[]arr1=new int[10];
        Scanner sc=new Scanner(System.in);
        public void input(){
        System.out.println("Enter the array elements:");
        for(int i=0;i<5;i++)
        {
            arr1[i]=sc.nextInt();
        }
    }
    public void output(){
        System.out.println("The array element is:");
        for(int i=0;i<5;i++)
        {
           System.out.print(arr1[i]+" ");
        }
    }

}

  class array1 {
    public static void main(String[] args)
    {
        r1 obj=new r1();
        obj.input();
        obj.output();
    }
    
}
