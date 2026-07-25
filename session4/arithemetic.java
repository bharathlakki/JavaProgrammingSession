package session4;
import java.util.Scanner;
public class arithemetic {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter First term: ");
        int ft=sc.nextInt();
        System.out.print("Enter Common diff: ");
        int d=sc.nextInt();
        System.out.print("Enter no of Terms: ");
        int no=sc.nextInt();
        int term=0;
        for(int i=1;i<no;i++){
            term=ft+i*d;
            System.out.println(term+" ");
        }
    }


    
}
