package day11;
import java.util.*;
public class ex1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Text: ");
        String txt = sc.nextLine();
        String[] word = txt.split(" ");
        // 1. Reverse Entire Sentence
        System.out.println("Reverse Entire Sentence:");
        for (int i = txt.length() - 1; i >= 0; i--) {
            System.out.print(txt.charAt(i));
        }
        System.out.println();
        // 2. Reverse Word Order
        System.out.println("Reverse Word Order:");
        for (int i = word.length - 1; i >= 0; i--) {
            System.out.print(word[i] + " ");
        }
        System.out.println();
        // 3. Reverse Every Word
        System.out.println("Reverse Every Word:");
        for (int i = 0; i < word.length; i++) {
            for (int j = word[i].length() - 1; j >= 0; j--) {
                System.out.print(word[i].charAt(j));
            }
            System.out.print(" ");
        }

        sc.close();
    }
}