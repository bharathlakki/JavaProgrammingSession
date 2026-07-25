package day12.java;
import java.util.Scanner;
public class e1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Num: ");
        int n = sc.nextInt();
        for(int i=n;i>=0;i--){
            System.out.print("The Decending order is: "+n);
        }
    }
}

/*
Use of Recursion

> No need use looping
> Code is Optimize
> Speed Execution

DisAdvantages
> Consume more Memory

Ex- Print given number is Decending Oreder without using Loop.
input: 10

output: 10 9 8 7 6 5 4 3 2 1

*/
