import java.util.*;
class movezeroes{
    public static void move(int[] arr){
        int start = 0;
        int n = arr.length;
        for(int i =0;i<n;i++){
            if(arr[i] != 0){
                arr[start] = arr[i];
                start++;
            }
        }
        for(int i = start;i<n;i++){
            arr[i] = 0;
        }
    }
    public static void main(String args[]){
        int[] arr= {1,2,0,3,4,0,5,0};
        move(arr);
        for(int i:arr){
            System.out.print(i);
        }
    }
}