import java.util.Scanner;
//not finish
public class hw10 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int xc=sc.nextInt();
        int yc=sc.nextInt();
        int r=sc.nextInt();
        int v=sc.nextInt();
        int n=sc.nextInt();
        //create array
        double[] houseX=new double[n];
        double[] houseY=new double[n];
        boolean[] isAffected=new boolean[n];
        //input x,y
        for(int i=0;i<n;i++){
            houseX[i]=sc.nextDouble();
            houseY[i]=sc.nextDouble();
        }
        int totalAffectedHouse=0; //count affected house
        while(v>=1.0) //v < 1 = stop
        {
            //check house
            for(int i=0;i<n;i++){
                if(!isAffected[i]) //house haven't affected
                {
                    double distance=Math.sqrt(Math.pow(houseX[i]-xc,2)+Math.pow(houseY[i]-yc,2));
                    //house affected
                    if(distance<=r){
                        isAffected[i]=true;
                        totalAffectedHouse++;
                    }
                }
            }
            //update value
            xc-=v;
            r*=0.2;
            v*=0.2;
        }
        System.out.println(totalAffectedHouse);
    }
}
