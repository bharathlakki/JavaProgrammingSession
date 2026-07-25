package practice.ifelse;
import java.util.*;
public class prime {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number: ");
        int num = sc.nextInt();
        int count=0;
        for(int i=1;i<=num;i++){
            if(num%i==0){
                count++;
            }
        }
        if(count==2){
            System.out.print("The Given Number is Prime Number");
        }else{
            System.out.print("The Given Number is Not a Prime Number");
        }
    }
}
