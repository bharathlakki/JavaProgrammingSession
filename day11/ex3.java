package day11;
import java.util.*;
public class ex3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String txt = sc.nextLine();
        String word[] =txt.split(" ");
            for(int i=0;i<=word.length-1;i++){
            System.out.print(Character.toUpperCase(word[i].charAt(0)));
            for(int j=1;j<word[i].length();j++){
                System.out.print(word[i].charAt(j));
            }
            System.out.print(" ");
        }
    }
    
}
