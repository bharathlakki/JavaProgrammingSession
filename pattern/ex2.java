package pattern;
import java.util.*;
public class ex2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number: ");
        int n = sc.nextInt();
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print("*");
                if(j!=n-1){//no Spaces at the end
                    System.out.print("-");
                }
            }
            System.out.println();
        }
    }
    
}
