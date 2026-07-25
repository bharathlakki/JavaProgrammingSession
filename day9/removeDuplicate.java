package day9;
import java.util.Scanner;
public class removeDuplicate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int[] temp = new int[n];
        int cnt = 0;
        for(int i = 0; i < n; i++) {
            boolean flag = true;

            for(int j = 0; j < cnt; j++) {
                if(arr[i] == temp[j]) {
                    flag = false;
                    break;
                }
            }

            if(flag) {
                temp[cnt++] = arr[i];
            }
        }
        System.out.print("Array after removing duplicates: ");
        for(int i = 0; i < cnt; i++) {
            System.out.print(temp[i] + " ");
        }
        sc.close();
    }
}