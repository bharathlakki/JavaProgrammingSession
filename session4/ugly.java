package session4;
import java.util.Scanner;

public class ugly {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter No: ");
        int no = sc.nextInt();
        int m = no;

        int arr[] = {2,3,5};

        if(no <= 0){
            System.out.println("Not Ugly");
            return;
        }

        for(int factor : arr){
            while(no % factor == 0){
                no /= factor;
            }
        }

        if(no == 1){
            System.out.println(m + " is Ugly Number");
        }
        else{
            System.out.println(m + " is Not Ugly Number");
        }
    }
}