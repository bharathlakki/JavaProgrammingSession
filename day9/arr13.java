package day9;


import java.util.Scanner;

public class arr13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<n;i+=2){
            System.out.println("Alternate Elements: "+arr[i]);
        }
        //System.out.print("Alternate Elements: ");
        sc.close();
    }
}
