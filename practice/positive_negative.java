package practice;
import java.util.*;
public class positive_negative {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Number: ");
        int num=sc.nextInt();
        if(num>0){
            System.out.print("The Given number is Positive");
        }else if(num==0){
            System.out.println("The Given number is Zero");
        }else{
            System.out.print("The Given number is Negative");
        }
        sc.close();
    }
}
