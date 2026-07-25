package session4;
import java.util.Scanner;
public class prime {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter num: ");
        int num=sc.nextInt();
        int count=0;
        for(int i=1;i<=num;i++){
            if(num%i==0){
                count++;
            }
        }
        if(count==2){
            System.out.println("The Given number is Prime Number: "+num);
        }else{
            System.out.println("The Given number is not Prime Number: "+num);
        }
    }
}
