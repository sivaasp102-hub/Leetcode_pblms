import java.util.*;
class ksmallest{
    public static void sort(int[] arr){
        for(int i =0;i<arr.length-1;i++){
            for(int j = i+1; j<arr.length;j++){
                if(arr[i] > arr[j]){
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
    }
    public static int kremove(int[] arr, int k){
        int s = arr.length;
        int res = arr.length - k;
        return res;
    }

    public static int max(int[] arr, int k){
        int index = kremove(arr, k);
        int m = arr[0];
        for(int i = 0;i<index;i++){
            if(m < arr[i]){
                m = arr[i];
            }
        }
        return m;
    }
    public static void main(String args[]){
        int[] arr= {7,10,4,3,20,15};
        int k = 3;
        sort(arr);
        int value = max(arr,k);
        System.out.print(value);
    }
}