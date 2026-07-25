package practice;
import java.util.*;
public class emptyString {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter String: ");
        String word=sc.nextLine();
        if(word.isEmpty()){
            System.out.print("The given String is empty");
        }else{
            System.out.print("The Given String is not Empty");
        }
    }
}
