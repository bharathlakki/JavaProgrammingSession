package practice;
import java.util.*;
public class divi2And3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Num: ");
        int num=sc.nextInt();
        if(num%2==0&&num%3==0){
            System.out.print("The Given number is a Divisible of 2 and 3");
        }else{
            System.out.print("The Given number is Not Divisible of 2 and 3");
        }  
    }
}
