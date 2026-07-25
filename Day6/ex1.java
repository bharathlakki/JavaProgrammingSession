package Day6;
import java.util.Scanner;
public class ex1 {
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        int[][] bell=new int[n+1][n+1];
        bell[0][0]=1;
        for(int i=1;i<=n;i++){
            bell[i][0]=bell[i-1][i-1];
            for(int j=1;j<=i;j++){
            }
        }
        for(int i=0;i<=n;i++){
            System.out.print(bell[i][0]+",");
        }
    }   
}