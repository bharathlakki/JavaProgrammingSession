package practice.ifelse.ifelse;
import java.util.*;
public class ex1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter The Operator(+,-,%,/): ");
        char ope=sc.next().charAt(0);
        System.out.print("Enter num1: ");
        int num1=sc.nextInt();
        System.out.print("Enter num2: ");
        int num2=sc.nextInt();
        float result;
        if(ope=='+'){
            result=num1+num2;
            System.out.print("The Addition of Two numbers is: "+result);
        }else if(ope=='-'){
            result=num1-num2;
            System.out.print("The Difference of Two numbers is: "+result);
        }else if(ope=='/'){
            result=num1/num2;
            System.out.print("The Division of Two numbers is: "+result);
        }else if(ope=='%'){
            result=num1%num2;
            System.out.print("The Remainder of Two numbers is: "+result);
        }
    }  
}
