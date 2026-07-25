package session4;
import java.util.*;
public class diatomic {
    public static void main(String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter No:");
        int no = sc.nextInt();
        int s[] = new int[no];
        if (no > 0) s[0] = 0;
        if (no > 1) s[1] = 1;
        for(int i = 2; i < no; i++){
            if(i % 2 == 0){
                System.out.println("Even : " + s[i/2]);
                s[i] = s[i/2];
            } else {
                s[i] = s[(i-1)/2] + s[(i+1)/2];
                System.out.println("Odd : " + s[i]);
            }
        }
        sc.close();
    }
}
