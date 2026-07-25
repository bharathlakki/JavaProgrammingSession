package session2;
import java.util.Scanner;
public class ex3 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Character: ");
        char ch=sc.next().charAt(0);
        int as=ch;
        if(as>=65&&as<=90){
            System.out.println("Character :"+ch+" Capital Letter");
        }
        else if(as>=97 &&as<=122){
            System.out.println("Character: "+ch+" Small Letter");
        }else if(as>=48&&as<=57){
            System.out.println("Character: "+ch+" Number");
        }else if(as>=33 && as<=47 ){
            System.out.println("Character: "+ch+"Symbol");
        }else if(as>=58 && as<=64){
            System.out.println("Character: "+ch+ "Symbol");
        }else if(as>=91&& as<=96){
            System.out.println("Character: "+ch+ "Symbol");
        }
        else if(as>=123&&as<=126){
            System.out.println("Character: "+ch+ "Symbol");
        }

    }
    
}
