package practice;
import java.util.*;
public class multipuleof4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Num: ");
        int   num = sc.nextInt();
        if(num%4==0){
            System.out.print("The Given Number is Multipule of 4");
        }else{
            System.out.print("The Given Number is Not multipule of 4");
        }
    }
}
