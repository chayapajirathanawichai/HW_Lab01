import java.util.Scanner;
public class hw7 {
    public static void main(String[] args) {
        Scanner bro=new Scanner(System.in);
        System.out.print("Please input x,n: ");
        int x=bro.nextInt();
        int n=bro.nextInt();
        int sum=0;
        for(int i=0;i<=n;i++){
            sum+=(Math.pow(x, i));
        }
        System.out.println("Output is: "+sum);
    }
}
