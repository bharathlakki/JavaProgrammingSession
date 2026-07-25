package day12.java;
import java.util.*;
public class powerOfNumber {
    static int power(int base,int exp){
        if(exp==0)
            return 1;
        return base*power(base,exp-1);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter No: ");
        int no = sc.nextInt();
        System.out.print("Enter Exponential value: ");
        int exp=sc.nextInt();
        System.out.println("Power is:"+power(no,exp));
    } 
}
