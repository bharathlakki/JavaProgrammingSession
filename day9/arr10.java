package day9;

import java.util.Scanner;

public class arr10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int positive = 0, negative = 0;
        for(int i=0; i<n;i++){
            if(arr[i]>0){
                positive++;
            }else if(arr[i]<0){
                negative++;
            }
        }
        System.out.println("Positive count: " + positive);
        System.out.println("Negative count: " + negative);
        sc.close();
    }
}
