package session4;
import java.util.Scanner;
public class Triangular {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int no=sc.nextInt();
        int n=1;
        boolean flag=false;
        while(true){
            int tnum=n*(n+1)/2;
            System.out.print(tnum+" ");
            if(tnum==no){
                flag=true;
                break;
            }
            else if(tnum>no){
                break;
            }
            n++;
        }
        if(flag){
            System.out.println("\n"+no+" Can form Triangle");
        }else{
            System.out.println("\n"+no+"Can't form Triangle");
        }
    }
}