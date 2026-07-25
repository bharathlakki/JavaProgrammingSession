package day10;
import java.util.*;
public class password {
    public static void main(String[] args){
        Random r = new Random();
        String str1 = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz1234567890!@#$%^&*()_+=";
        String Password="";
        for(int i=1;i<=6;i++){
            Password +=str1.charAt(r.nextInt(str1.length()));
        }
        System.out.println("New Password is:"+Password);
    }
}
