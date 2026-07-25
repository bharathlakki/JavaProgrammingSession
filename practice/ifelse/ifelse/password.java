package practice.ifelse.ifelse;
import java.util.*;
public class password {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Password");
        String pass = sc.nextLine();
        boolean hasUpper=false;
        boolean hasDigit=false;
        boolean hasLower=false;
        boolean hasSpecial=false;
        for(int i=0;i<pass.length();i++){
            char ch = pass.charAt(i);
            if(Character.isUpperCase(ch)) hasUpper=true;
            else if(Character.isDigit(ch)) hasDigit=true;
            else if(Character.isDigit(ch)) hasLower=true;
            else hasSpecial=true;
        }
        if (pass.length() < 8) {
            System.out.println("It is Weak Password! (Must be at least 8 characters long)");
        } else if (hasUpper && hasLower && hasDigit && hasSpecial) {
            System.out.println("It is a Strong Password!");
        } else if ((hasUpper || hasLower) && hasDigit) {
            System.out.println("It is a Medium Password! (Add special characters and mix case for strong)");
        } else {
            System.out.println("It is a Weak Password! (Too simple)");
        } 
    }
    
}
