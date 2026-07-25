package Day6;
import java.util.Scanner;
public class ex3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int a=0;
        for(int i=1;i<=n;i++){
            a=a*10+1;
            System.out.println(a+" ");
        }
    }   
}
