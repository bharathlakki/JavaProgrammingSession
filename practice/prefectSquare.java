package practice;
import java.util.*;
public class prefectSquare {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Num: ");
        int num=sc.nextInt();
        int sqrt = (int) Math.sqrt(num);
        if(sqrt*sqrt==num){
            System.out.print("The Given Number is a Perfect Square");
        }else{
            System.out.print("The Given number is Not a Perfect Square");
        }

    }
    
}
