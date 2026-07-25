package practice.ifelse;
import java.util.*;
public class ex5 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Num: ");
        int num=sc.nextInt();
        if(num%7==0){
            System.out.print("The Given number is Multipule of 7");
        }else{
            System.out.print("The Given number is not a Multipule of 7");
        }
    }
}
