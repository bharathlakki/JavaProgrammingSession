package practice;
import java.util.*;
public class perfectCube {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Num: ");
        int num = sc.nextInt();
        int cube=(int) Math.cbrt(num);
        if(cube*cube*cube==num){
            System.out.print("The Given number is Perfect Cube");
        }else{
            System.out.print("The Given Number is not a Perfect Cube");
        }
    }
}
