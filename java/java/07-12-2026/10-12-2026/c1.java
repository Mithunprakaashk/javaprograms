import java.util.Scanner;
class C1{
    Scanner sc = new Scanner(System.in);
    int r,c;
    System.out.println("Enter  the no of rows:");
    r=sc.nextInt();
    System.out.println("Enter  the no of columns:");
    c=sc.nextInt();
    int [][] a = new int[r][c];
    System.out.println("Enter the elements of the array:");
    for(int i=0;i<r;i++){
        for(int j=0;j<c;j++){
            a[i][j]=sc.nextInt();
        }
    }
    int left=0,right=c-1,top=0,bottom=r-1;
    while(left<=right && top<=bottom){
        for(int j=left;j<=right;j++){
            System.out.print(a[top][j]+" ");
        }
        top++;
        for(int i=top;i<=bottom;i++){
            System.out.print(a[i][right]+" ");
        }
        right--;
        if(top<=bottom){
            for(int j=right;j>=left;j--){
                System.out.print(a[bottom][j]+" ");
            }
            bottom--;
        }
        if(left<=right){
            for(int i=bottom;i>=top;i--){
                System.out.print(a[i][left]+" ");
            }
            left++;
        }
    }

}