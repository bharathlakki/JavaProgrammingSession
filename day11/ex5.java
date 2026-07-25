package day11;
import java.io.Console;
import java.util.Random;
public class ex5 {
    public static void main(String[] args){
        Console console=System.console();
        Random random=new Random();
        char[] word = console.readPassword("Enter Word:");
        for(int i=0;i<word.length;i++){
            word[i]=Character.toUpperCase(word[i]);
        }
        for(int i=word.length-1;i>0;i--){
            int j = random.nextInt(i+1);
            char temp = word[i];
            word[i] =  word[j];
            word[j]=temp;
        }
        for(char ch    : word){
            System.out.print(ch);
        }
    }
}
