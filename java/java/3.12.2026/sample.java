import java.util.Scanner;
class sample{
  public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    system.out.println("Enter Student Name:");
    int name=sc.nextInt();
    int[] marks=new int[5];
    for(int i=0;i<5;i++){
      marks[i]=sc.nextInt();
    }
    int sum=0;
    for(int i=0;i<5;i++){
      sum+=marks[i];
    }
    System.out.println("Total Marks:"+sum);
    int avg=sum/5;
    if(avg>=85){
      System.out.println("Grade A");
    }
    else if(avg>=70){
      System.out.println("Grade B");
    }
    else if(avg>=50){
      System.out.println("Grade C");
    }
    else{
      System.out.println("Fail");
    }
  }
}
                        
    