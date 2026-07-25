package session2;
import java.util.Scanner;
public class ex6 {
    public static void main(String[] args){
        System.out.print("Enter Num: ");
        Scanner sc = new Scanner(System.in);
        int num=sc.nextInt();
        if(num%11==0 && num%5==0){
            System.out.println("The Number is divisible by both 5 and 11");
        }else{
            System.out.println("The number is not Divisible");
        }
    }
}

class Absolute{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("ENter Negative number: ");
        int num = sc.nextInt();
        System.out.println("Abosulate Value is: "+Math.abs(num));
    }
}