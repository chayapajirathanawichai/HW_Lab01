import java.util.Scanner;
public class hw9 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        //int round=0;
        int max=0;
        int j=0;
        for(;;){
            int a=sc.nextInt();
            //round++;
            if(a==0){
                break;
            }
            else{
                if(a>max){
                    max=a;
                    j=1; //reset for count latest max
                }
                else if (a==max) {
                        j++;
                    }
            }
        }
        System.out.printf("%d %d",max,j);
    }
}
