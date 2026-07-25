package classpractice;
import java.util.Scanner;
import java.util.Arrays;
public class ex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String : ");
        String str = sc.nextLine();
        for (int i = str.length() - 1; i >= 0; i--) {
            System.out.print(str.charAt(i));
        }
    }
}

//ex2

class ex2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String : ");
        String str = sc.nextLine();
        String reverse = "";
        for (int i = str.length() - 1; i >= 0; i--) {
        reverse+=str.charAt(i);
        }
        if (str.equals(reverse))
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");
    }
}

//ex3

class ex3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String : ");
        String str = sc.nextLine().toLowerCase();
        int vowels = 0;
        int consonants = 0;
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                    vowels++;
                }else{
                    consonants++;
                }
            }
        }
        System.out.println("Vowels      : " + vowels);
        System.out.println("Consonants  : " + consonants);
    }
}

//ex4

class ex4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int upper = 0;
        int lower = 0;
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if(Character.isUpperCase(ch)){
                upper++;
            }else{
                lower++;
            }
        }
        System.out.println("Uppercase : " + upper);
        System.out.println("Lowercase : " + lower);
    }
}

//ex5
class ex5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int letters = 0;
        int digits = 0;
        int special = 0;
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if(Character.isDigit(ch)){
                digits++;
            }else if(Character.isLetter(ch)){
                letters++;
            }else{
                special++;
            }
        }
        System.out.println("Letters : " + letters);
        System.out.println("Digits : " + digits);
        System.out.println("Special Characters : " + special);
    }
}

//ex6
class ex6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if(Character.isUpperCase(ch)){
                System.out.print(Character.toLowerCase(ch));
            }else{
                System.out.print(Character.toUpperCase(ch));
            }
        }
    }
}


//ex7
class ex7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String sentence = sc.nextLine();
        String[] words = sentence.split(" ");
        for (int i = words.length - 1; i >= 0; i--) {
            System.out.print(words[i]+" ");
        }
    }
}

//ex8
class ex8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String sentence = sc.nextLine();
        String[] words = sentence.split(" ");
        String longest = words[0];
        String shortest = words[0];
        for (int i = 1; i < words.length; i++) {
            if(words[i].length()>longest.length());
                longest=words[i];
            if(words[i].length()>shortest.length());
                shortest=words[i];
        }
        System.out.println("Longest Word  : " + longest);
        System.out.println("Shortest Word : " + shortest);
    }
}

//ex9

class ex9 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String sentence = sc.nextLine().toLowerCase();
        String[] words = sentence.split(" ");
        for (int i = 0; i < words.length; i++) {
            char proper=words[i].istoUpperCase(proper);

            System.out.print(proper + " ");
        }
    }
}


// ex-10

