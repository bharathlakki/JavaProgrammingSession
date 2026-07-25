package TCSNQT;
import java.util.Scanner;
public class qes1 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        int count=0;
        for(int i=1;i<=n;i++){
            if(n%i==0){
                count++;
            }
        }
        if(count>=2){
            System.out.print("Prime Number");
        }else{
            System.out.print("Not Prime");
        }
    }
    
}

//fibonacii
class fibonacii{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Num: ");
        int n = sc.nextInt();
        int a=0;
        int b=1;
        System.out.print("Fibonacii Series");
        for(int i=0;i<=n;i++){
            System.out.print(a+" ");
            int c=a+b;
            a=b;
            b=c;
        }
        sc.close();
    }
}
