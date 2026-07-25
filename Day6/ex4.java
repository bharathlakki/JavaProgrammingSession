package Day6;
import java.util.Scanner;
public class ex4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of digits: ");
        int n = sc.nextInt();
        long repunit = 0;
        for (int i = 0; i < n; i++) {
            repunit = repunit * 10 + 1;
        }
        System.out.println("Repunit Number: " + repunit);
        sc.close();
    }
}
