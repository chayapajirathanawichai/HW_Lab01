import java.util.Scanner;
public class hw8 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Please input n,a0 and a1: ");
        int n=sc.nextInt();
        int a0=sc.nextInt();
        int a1=sc.nextInt();
        System.out.printf("Output is: %d %d ",a0,a1);
        for(int k=2;k<=n;k++){
            int ans=(int)(Math.pow(k,2)*a1)-a0+(int)(Math.pow(3,k));
            System.out.print(ans+" ");
            a0=a1;
            a1=ans;
        }
    }
}
