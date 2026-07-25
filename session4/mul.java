package session4;
import java.util.Scanner;
public class mul {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int num=sc.nextInt();
        int sum=1;
        int Num=Math.abs(num);
        while(num>0){
            sum=sum*(num%10);
            num=num/10;
        }
        System.out.println(sum);
    }
}


