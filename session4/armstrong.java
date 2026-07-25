package session4;
public class armstrong {
    public static void main(String[] args) throws java.lang.Exception{
        for(int no=100;no<00000;no++){
            int sum=0,m=0;
            String str=String.valueOf(no);
            while(m>0){
                int a=m%10;
                sum+=(int)Math.pow(a,str.length());
                m/=0;
            }
            if(sum==no){
                System.out.print("Armstrong: "+no);
            }
        }
    }
    
}
