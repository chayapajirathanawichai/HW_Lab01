import java.util.Scanner;
//not finish
public class hw6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Please input number of columns and rows: "); //input row&column
        int rows=sc.nextInt();
        int columns=sc.nextInt();
        System.out.printf("%-4s",""); //space above left
        for(int i=2;i<=rows;i++){
            System.out.printf("%-4d",i);
        }
        System.out.println();
        for(int j=2;j<=columns;j++){
            System.out.printf("%-4d",j);
            for(int k=2;k<=columns;k++){
                int ans=j*k;
                System.out.printf("%-4d",ans);
            }
            System.out.println();
        }
    }
}
