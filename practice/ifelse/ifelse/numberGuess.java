package practice.ifelse.ifelse;
import java.util.*;
public class numberGuess {
    public static void main(String[] args){
        Random r = new Random();
        Scanner sc = new Scanner(System.in);
        int num=r.nextInt(10)+1;
        System.out.print("Enter Your Guessing Number: ");
        int n = sc.nextInt();
        if(n==num){
            System.out.print("You Won Your Guess is Correct");
        }else{
            System.out.print("Opppsss Try Again"+" The Number is: "+num);
        }
    }
}
