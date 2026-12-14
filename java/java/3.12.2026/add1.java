import java.util.Scanner;
class array1{
    int[]a=new int[10];
    Scanner sc=new Scanner(System.in);
   
    void input(){
        System.out.println("enter 5 values:");
    for(int i=0;i<5;i++){
        
        a[i]=sc.nextInt();
        
    }
    int sum=a.length;
    for(int i=0;i<sum;i++){
    
        System.out.println(a[i]+"");
    }

    }
}
class add1{
    public static void main(String args[]){
        array1 obj = new array1();
        obj.input();
    }
}