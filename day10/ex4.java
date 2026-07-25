package day10;

public class ex4 {
    public static void main(String[] args){
        String s1=new String("klu");
        String s2=new String("klu");
        String s3=s1;
        System.out.println(s1==s3);
        System.out.println(s1.equals(s2));
    }    
}
