package day11;

import java.util.*;

public class ex2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Sentence: ");
        String txt = sc.nextLine();

        for (int i = 0; i < txt.length(); i++) {
            if (txt.charAt(i) >= 'A' && txt.charAt(i) <= 'Z') {
                System.out.print((char) (txt.charAt(i) + 32));
            } else {
                System.out.print(txt.charAt(i));
            }
        }

        sc.close();
    }
}