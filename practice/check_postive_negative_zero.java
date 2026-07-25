package practice;
import java.util.*;
public class check_postive_negative_zero {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number: ");
        int num=sc.nextInt();
        if(num>0){
            System.out.print("The Given Number is Positive");
        }if(num==0){
            System.out.print("The Given Number is Zero");
        }
        if(num<0){
            System.out.print("The Given Number is Negative");
        }
    } 
}
