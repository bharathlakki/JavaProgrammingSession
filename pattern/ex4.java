package pattern;
import java.util.*;
public class ex4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Rows: ");
        int row=sc.nextInt();
        System.out.print("Enter Col: ");
        int Col = sc.nextInt();
        for(int i=0;i<Col;i++){
            for(int j=0;j<row;j++){
                if(i==0||i==Col-1||j==0||j==row-1)
                    System.out.print("*");
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    
}
