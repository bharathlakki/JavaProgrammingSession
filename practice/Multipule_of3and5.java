package practice;
import java.util.*;
public class Multipule_of3and5 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Num: ");
        int num=sc.nextInt();
        if(num%3==0 && num%5==0){
            System.out.print("The Given number is Divisible of Both 3 and 5");
        }else{
            System.out.print("The Given Number is Not Divisible by 3 and 5");
        }
    }
}
