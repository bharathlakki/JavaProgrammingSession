import java.util.*;
class ATM {
    static int p;
    public ATM() {
        System.out.println(" WELCOME TO CANARA BANK");
    }
    public ATM(int p) {
        ATM.p = p;
    }
    public ATM(int amt, char t) {
        if (t == 'D') {
            p = p + amt;
            System.out.println("You have Deposited : " + amt + " Rs/-");
        }
        else if (t == 'W') {
            if (amt <= p) {
                p = p - amt;
                System.out.println("You have Withdrawn : " + amt + " Rs/-");
            } else {
                System.out.println("Insufficient Balance!");
            }
        }
    }
    public ATM(char t) {
        if (t == 'B') {
            System.out.println("Balance Amount is : " + p + " Rs/-");
        }
    }
}
public class ATMprg {
    static ATM d;
    static int P;
    static void options() {
        Scanner sc = new Scanner(System.in); ///User Input
        
        System.out.println("           MENU");
        System.out.println("\n==============================");
        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. Balance");
        System.out.println("4. Quit");
        System.out.print("Select One Option : ");
        int n = sc.nextInt();
        if (n == 1) {//for Deposit
            System.out.print("Enter Amount to Deposit : ");
            P = sc.nextInt();
            d = new ATM(P, 'D');
            options();
        }
        else if (n == 2) { //for Withdraw
            System.out.print("Enter Amount to Withdraw : ");
            P = sc.nextInt();
            d = new ATM(P, 'W');
            options();
        }
        else if (n == 3) {   //for Balance
            d = new ATM('B');
            options();
        }
        else if (n == 4) {  //for Exit
            System.exit(0);
        }
        else {
            System.out.println("Invalid Choice!");
            options();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);//object creating
        d = new ATM();
        System.out.print("Enter Principal Amount : ");
        P = sc.nextInt();
        d = new ATM(P);
        options();
    }
}