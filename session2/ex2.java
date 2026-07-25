package session2;
import java.util.Scanner;
public class ex2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Character: ");
        char ch = sc.next().charAt(1);
        int as=ch;
        System.out.println("Character is: "+ch+" Ascii: "+as);
    } 
    
}
