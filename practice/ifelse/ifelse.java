package practice.ifelse;
import java.util.*;
public class ifelse {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Num: ");
        int num=sc.nextInt();
        if(num>=0){
            System.out.print("The Given number is Positive Number");
        }else{
            System.out.print("The Given number is negative Number");
        }
    }
}
