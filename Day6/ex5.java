package Day6;
import java.util.Scanner;
public class ex5 {
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        int n=sc.nextInt();
        for(int num=1;num<=n;num++){
            int temp=num,sum=0;
            while(temp>0){
                sum=sum+temp%10;
                temp=temp/10;
            }
            if(sum!=0&&num%sum==0)
                System.out.println(num+" ");
        }
        
    }
}
