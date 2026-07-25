package day11;
import java.io.Console;
public class ex6 {
    public static void main(String[] args){
        Console console = System.console();
        String decode=" ";
        char[] word = console.readPassword("Enter Word:");
        String s  = new String(word);
        for(int i =0;i<s.length();i++){
            char ch = s.charAt(i);
            ch = (char)(ch-5);
            decode+=ch;
        }
        System.out.print("Secret code:"+decode);

    }   
}