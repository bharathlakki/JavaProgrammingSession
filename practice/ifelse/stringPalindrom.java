package practice.ifelse;
import java.util.*;
public class stringPalindrom {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Word: ");
        String word=sc.nextLine();
        String rev="";
        for(int i=word.length()-1;i>=0;i--){
            rev=rev+word.charAt(i);
        }
        if(word.equals(rev)){
            System.out.print("It is a Palindrom String");
        }else{
            System.out.print("It is not a Palindrom String");
        }
    }
}
