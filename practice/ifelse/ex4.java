package practice.ifelse;
import java.util.*;
public class ex4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        char letter = sc.next().charAt(0);
        boolean bol=false;
        char[] letters={'a','b','c','d','e','f','g','h','i','j','k','l','m','n','o','p','q','r','s','t','u','v','w','x','y','z','A','B','C','D','E','F','G','H','I','J','K','L','M','N','O','P','Q','R','S','T','U','V','W','X','Y','Z'};
        for(char ch :letters){
            if(letter==ch)
                bol=true;
                break;
        }
        if(bol=true){
            System.out.print("It is a Letter");
        }else{
            System.out.print("It is not a Letter");
        }
    }
}
