package pattern;
import java.util.*;
public class ex3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Rows Number: ");
        int n = sc.nextInt();
        System.out.print("Enter Col Number: ");
        int col=sc.nextInt();
        for(int i=0;i<n;i++){
            for(int j=0;j<col;j++){
                System.out.print("*");
                if(j!=col-1){
                    System.out.print("-");
                }
            }
            System.out.println();
        }
    }
    
}
