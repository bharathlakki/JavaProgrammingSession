package Day6;
import java.util.Scanner;
class SylvesterSequence {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        long[] terms = new long[n];
        terms[0] = 2;
        System.out.print(terms[0]+",");
        for(int i=1;i<n;i++){
            long product = 1;
            for(int j=0;j<i;j++){
                product *= terms[j];
            }
            terms[i] = product;
            System.out.print(terms[i]+",");
        }
        

    }
}