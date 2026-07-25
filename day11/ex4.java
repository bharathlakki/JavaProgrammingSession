package day11;
import java.io.Console;
import java.util.Scanner;
public class ex4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Console console = System.console();
        String secretWord;
        char[] password = console.readPassword("Enter Secret Word: ");
        secretWord=new String(password).toUpperCase();
        System.out.println("=============== WORD GUESS GAME===============");
        System.out.println("Hint:");
        System.out.println("-> Starting Letter:"+secretWord.charAt(0));
        System.out.println("-> Ending Letter:"+secretWord.charAt(secretWord.length()-1));
        System.out.print("\nGuess the Word:");
        String guess = sc.next().toUpperCase();
        if(guess.equals(secretWord)){
            System.out.println("\nCongratulations!");
            System.out.println("Correct Answer.");
            System.out.println("You Won!");
        }else{
            System.out.println("\nWrong Guess!");
            System.out.println("Correct Word:"+secretWord);
            System.out.println("Better Luck Next Time!");
        }
    }
    
}
