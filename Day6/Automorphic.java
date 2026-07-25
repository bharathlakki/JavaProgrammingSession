package Day6;
import java.util.Scanner;
class Automorphic {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int sq = n*n;
        if(n%10 == sq%10){
            System.out.println("Automorphic number");
        }
        else{
            System.out.println("Not an Automorphic number");
        }   
    }
}
