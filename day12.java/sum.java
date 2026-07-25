package day12.java;
import java.util.*;
public class sum {
    static int sumdigit(int no){
        if(no==0)
            return 0;
        return (no%10)+sumdigit(no/10);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter No: ");
        int no = sc.nextInt();
        System.out.println(sumdigit(no));
    }
    
}
