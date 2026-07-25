package session2;
import java.util.Scanner;
public class ex4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a: ");
        int a = sc.nextInt();
        System.out.print("Enter b: ");
        int b = sc.nextInt();
        System.out.print("Enter c: ");
        int c = sc.nextInt();
        if(a>b && a>c){
            System.out.println("A is greater");
        }
        else if(b>a&&b>c){
            System.out.println("B is Greater");
        }else{
            System.out.println("C is Greater");
        }
    }
}
