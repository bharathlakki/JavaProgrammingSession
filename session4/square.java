package session4;

import java.util.Scanner;

    public class square {
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter number: ");
            int num=sc.nextInt();
            for(int i=num;i>=-num;i--){
                if(i>0){
                    System.out.println(-(i*i));
                }else{
                    System.out.println(i*i+" ");
                }
            }
        }
}
