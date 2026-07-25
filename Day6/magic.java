package Day6;
import java.util.Scanner;
public class magic {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int arr[][] = new int[3][3];
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        int sum = 0;
        for(int i = 0; i < 3; i++){
            sum += arr[0][i];
        }
        boolean magic = true;
        for(int i = 0; i < 3; i++){
            int row = 0, col = 0;
            for(int j = 0; j < 3; j++){
                row += arr[i][j];
                col += arr[j][i];
            }
            if(row != sum || col != sum){
                magic = false;
                break;
            }
        }
        int d1 = 0, d2 = 0;
        for(int i = 0; i < 3; i++){
            d1 += arr[i][i];
            d2 += arr[i][2 - i];
        }
        if(d1 != sum || d2 != sum){
            magic = false;
        }
        if(magic){
            System.out.println("Matrix is Magic");
        }else{
            System.out.println("Matrix is Not Magic");
        }
    }
}