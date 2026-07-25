package session4;
import java.util.Scanner;

public class prblm {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter No: ");
        int no = sc.nextInt();

        if(no <= 0){
            System.out.println("Enter a positive number");
            return;
        }

        int p[] = new int[no];

        if(no >= 1)
            p[0] = 1;
        if(no >= 2)
            p[1] = 1;
        if(no >= 3)
            p[2] = 1;

        for(int i = 3; i < no; i++){
            p[i] = p[i-2] + p[i-3];
        }

        System.out.println("Series:");

        for(int arr : p){
            System.out.print(arr + " ");
        }
    }
}