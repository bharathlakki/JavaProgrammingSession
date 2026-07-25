package session2;
import java.util.Scanner;
public class ex1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Num: ");
        int num=sc.nextInt();
        if(num>0&&num<10){
            System.out.println("You Entered Single Digit Number: "+num);
        }else if(num>10&&num<100){
            System.out.println("You Entered Double Digit Number: "+num);
        }else if(num>100&&num<1000){
            System.out.println("You Entered Three Digit Number: "+num);
        }else if(num>1000){
            System.out.println("Out of Bounds!");
        }
    }
    
}