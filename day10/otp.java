package day10;
import java.util.*;
public class otp {
    public static void main(String[] args){
        Random r = new Random();
        int otp=r.nextInt(9000)+1000;
        System.out.print("Otp is:"+otp);
    }
    
}
