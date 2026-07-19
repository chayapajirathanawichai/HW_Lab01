import java.util.Scanner;
public class hw2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the monthly saving amount: ");
        int money=sc.nextInt();
        double ans=0;
        //cal tax
        for(int i=1;i<=6;i++){
            ans=(ans+money)*(1+0.00417);
        }
        System.out.printf("After the six month,the account value is $%.2f",ans);
    }
}
