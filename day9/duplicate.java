package day9;

import java.util.Scanner;

public class duplicate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Duplicate elements: ");
        boolean found = false;

        for(int i = 0; i < n; i++) {
            for(int j = i + 1; j < n; j++) {
                if(arr[i] == arr[j]) {

                    boolean flag = false;

                    for(int k = 0; k < i; k++) {
                        if(arr[k] == arr[i]) {
                            flag = true;
                            break;
                        }
                    }

                    if(!flag) {
                        System.out.print(arr[i] + " ");
                        found = true;
                    }

                    break;
                }
            }
        }

        if(!found) {
            System.out.print("None");
        }

        sc.close();
    }
}