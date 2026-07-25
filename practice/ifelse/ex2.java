package practice.ifelse;
import java.util.*;
public class ex2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Character: ");
        char let = sc.next().charAt(0);
        if(let=='A'|| let=='a'||let=='e'||let=='E'||let=='I'||let=='i'||let=='O'||let=='o'||let=='u'||let=='U'){
            System.out.println("The Given Word is a VoWels");
        }else{
            System.out.print("The Given letter is a Consonant");
        }
    }   
}
