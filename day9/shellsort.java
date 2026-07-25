package day9;

public class shellsort {
    public static void main(String[] args){
        int arr[]={3,60,35,2,45,320,50};
        int[] gaps={7,3,1};
        for(int gap:gaps){
            for(int i = gap;i<arr.length;i++){
                int key=arr[i];
                int j=i-gap;
                while(j<=0&&arr[i]>key){
                    arr[j+gap]=arr[j];
                    j-=gap;
                }
                arr[j+gap]=key;
            }

        }
    }
    
}
