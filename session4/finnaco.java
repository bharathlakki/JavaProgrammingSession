package session4;
import java.util.Scanner;
public class finnaco {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num=sc.nextInt();
        int f1=0,f2=1,f3=0;
        for(int i=1;i<=num;i++){
            f3=f1+f2;
            System.out.println(f3+" ");
            f1=f2;
            f2=f3;
        }
    }
}