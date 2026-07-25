package day10;
import java.util.*;
public class game {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter You Name: ");
        String name = sc.next();
        System.out.println("Welcome "+name+"!");
        boolean won=false;
        int chances=3;
        int Luck_number=5;
        System.out.print("You have 3 Chances to guess the lucky number");
        System.out.println("------------------------------------------------------------");
        for(int i=1;i<=chances;i++){
            System.out.print("\nChoice"+i+" Enter Your Lucky Number(1-9): ");
            int n=sc.nextInt();
            if(n==Luck_number){
                System.out.print("Congratulations "+name);
                System.out.print("\n"+name+" Wins!");
                System.out.print("Thank you for Playing.");
                won=true;
                break;
            }
            else{
                System.out.print("Wrong! Try Again");
            }
            
        }
        if(!won){
            System.out.println("Game Over!");
            System.out.println("The Lucky Number was " + Luck_number);
        }
    }
    
}
