package session2;
import java.util.Scanner;
public class StringToint {
    public static void main(String[] args){
        String num="123";
        String num1="456";
        System.out.print("Sum is "+Integer.parseInt(num)+Integer.parseInt(num1));
    }
    
}


class Main {
    public static void main(String args[]){
        int i=0;
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter No : " );
        int no=sc.nextInt();
        for(;i++<no;){
            System.out.print(i + " ");
        } // i++
    }
}


