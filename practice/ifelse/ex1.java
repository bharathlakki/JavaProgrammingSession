package practice.ifelse;
import java.util.*;
public class ex1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Year: ");
        int Year=sc.nextInt();
        if(Year%4==0){
            System.out.print("The given Year is Leap Year");
        }else if(Year%100==0){
            System.out.print("The Given Year is not a Leap Year");
        }else if(Year%400==0){
            System.out.print("The Given Year is a Leap Year");
        }else{
            System.out.print("The Given Year is not a Leap Year");
        }
    }
    
}
