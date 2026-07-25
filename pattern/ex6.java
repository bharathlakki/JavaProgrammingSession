package pattern;
import java.util.*;
public class ex6 {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter n: ");
        int n=sc.nextInt();
        for(int i=n;i>0;i--){
            for(int j=n;j>0;j--){
                if(j==n||j==n-1)
                    System.out.print("* ");
            }
            System.out.println();
        }
    }
}
