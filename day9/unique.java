package day9;

import java.util.Scanner;

public class unique {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        for(int i = 0; i < n; i++) {
            boolean flag = false;
            for(int j = 0; j < n; j++) {
                if(i !=j&&arr[i]==arr[j]) {
                    flag = true;
                    break;
                }
            }
            if(flag) {
                System.out.print(arr[i]+" ");
            }
        }
        sc.close();
    }
}
