package practice.ifelse;
import java.util.*;
public class voteeligible {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Age: ");
        int age=sc.nextInt();
        if(age>18){
            System.out.print("Your Eligible for Voting");
        }else{
            System.out.print("OPPPS! Your not eligible for Voting");
        }
    }   
}
