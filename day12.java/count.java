package day12.java;
import java.util.*;
public class count {
    static int count(int no){
        if(no==0)
            return 0;
        return 1+count(no/10);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter No: ");
        int no = sc.nextInt();
        System.out.println(count(no));
    }
    
}
