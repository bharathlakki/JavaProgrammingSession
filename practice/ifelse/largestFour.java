package practice.ifelse;
import java.util.*;
public class largestFour {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter num1: ");
        int num1=sc.nextInt();
        System.out.print("Enter num2: ");
        int num2 = sc.nextInt();
        System.out.print("Enter num3: ");
        int num3 = sc.nextInt();
        System.out.print("Enter num4: ");
        int num4 = sc.nextInt();
        if(num1>=num2&&num1>=num3&&num1>=num4){
            System.out.print("NUM1 is greater: "+num1);
        }else if(num2>=num1&&num2>=num3&&num2>=num4){
            System.out.print("Num2 is greater: "+num2);
        }else if(num3>=num1&&num3>=num2&&num3>=num4){
            System.out.print("Num3 is greater: "+num3);
        }else{
            System.out.print("num4 is greater: "+num4);
        }
    }
    
}
