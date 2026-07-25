package practice.ifelse;
import java.util.*;
public class ex3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Year: ");
        String Year=sc.next();
        if(Year.endsWith("00")){
            System.out.print("The Given Year is Century Year");
        }else{
            System.out.print("The Given Year is not a Century Year");
        }

    }
    
}
