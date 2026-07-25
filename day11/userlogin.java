package day11;
import java.io.Console;
import java.util.*;
public class userlogin {
    public static String encrypt(char password){
        
    }
    public static void main(String[] args){
        Console console = System.console();
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        sc.nextLine();
        String Username[]=new String[n];
        String Password[]=new String[n];
        for(int i=0;i<n;i++){
            Username[i]=sc.nextLine();
        }
        for(int j=0;j<n;j++){
            Password[j]=sc.next();
        }
    }   
}
