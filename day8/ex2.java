package day8;
import java.util.Scanner;
public class ex2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int no = sc.nextInt();
        int num=1;
        int arr1[][][]=new int[no][no][no];
        int arr2[][][]=new int[no][no][no];
        int arr3[][][]=new int[no][no][no];
        for(int m=0;m<no;m++){
            System.out.println("Matrix: "+m);
            for(int i=0;i<no;i++){
                for(int j=0;j<no;j++){
                    arr1[m][i][j]=num;
                    arr2[m][i][j]=arr1[m][i][j];
                    arr3[m][i][j]=arr1[m][i][j]+arr2[m][i][j];
                    System.out.print(arr3[m][i][j]+" ");
                    num=num+100;
                }
                System.out.println();
            }
        }
    }
}