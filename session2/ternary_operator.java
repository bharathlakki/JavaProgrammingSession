package session2;
import java.util.Scanner;
public class ternary_operator {  // ?- True Part And : - False Part
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a: ");
        int a = sc.nextInt();
        System.out.print("Enter b: ");
        int b = sc.nextInt();
        System.out.print("Enter c: ");
        int c = sc.nextInt();
        System.out.println(a>b?a>c?"A is Greater":"C is big":b>c?"B is Greater":"C is big");
    }
}
