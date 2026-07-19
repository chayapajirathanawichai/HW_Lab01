import java.util.Scanner;
//cal interest rate
public class hw4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter balance and interest rate (e.g.,3 for 3%): ");
        int money=sc.nextInt();
        double rate=sc.nextDouble();
        double interest=money*(rate/1200);
        System.out.printf("The interest is %.5f",interest);
    }
}
