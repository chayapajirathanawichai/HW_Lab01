import java.util.Scanner;
public class hw1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter F: ");
        double fahrenheit=sc.nextDouble();
        System.out.println(fahrenheit+" fahrenheit");
        double celcius;
        celcius=(5.0/9.0)*(fahrenheit-32);
        System.out.printf("celcius: %.2f",celcius); //show 2 digit
    }
}
