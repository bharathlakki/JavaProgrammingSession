package Day6;
import java.util.Scanner;
public class squarefreenumber {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int num = 1; num <= n; num++){
            boolean flag = true;
            for(int i = 2; i * i <= num; i++){
                if(num % (i * i) == 0){
                    flag = false;
                    break;
                }
            }
            if(flag){
                System.out.println(num);
            }
        }
    }
}
