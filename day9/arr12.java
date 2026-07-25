package day9;

import java.util.Scanner;

public class arr12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int evenSum = 0, oddSum = 0;
        for(int i=0;i<n;i++){
            if(arr[i]%2==0){
                evenSum++;
            }else{
                oddSum++;
            }
        }
        System.out.println("Sum of even: " + evenSum);
        System.out.println("Sum of odd: " + oddSum);
        sc.close();
    }
}