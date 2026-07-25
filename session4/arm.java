package session4;
import java.util.Scanner;
public class arm {
    public static void main(String[] args) throws java.lang.Exception{
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int sum=0,a=0,m=0;
        m=num;
        while(num>0){
            a=num%10;
            sum=sum+(a*a*a);
            num=num/10;
        }
        if(sum==m){
            System.out.print("The given number is Armstrong");
        }else{
            System.out.println("The Given number is Not Armstrong number");
        }

    }
    
}
