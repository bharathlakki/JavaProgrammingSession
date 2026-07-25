package practice.ifelse;
import java.util.*;
public class smalletofThree {
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter Num1: ");
        int num1=sc.nextInt();
        System.out.print("Enter num2: ");
        int num2 = sc.nextInt();
        System.out.print("Enter num3: ");
        int num3 = sc.nextInt();
        if(num1<num2&&num1<num3){
            System.out.print("NUM1 is Smaller");
        }else if(num2<num1&&num2<num3){
            System.out.print("Num2 is Smaller");
        }else{
            System.out.print("Num3 is Smaller");
        }
    }
    
}
