package day8;
public class ex3 {
    public static void main(String[] args){
        int o1[]={1,2,3,4,5,6,7,8};
        int o2[]={1,2,3};
        int o3[]={1,2,3,4,5};
        int Twood[][]={o1,o2,o3};
        for(int s[]:Twood){
            for(int e:s){
                System.out.println(e+" ");
            }
        }
    }
}