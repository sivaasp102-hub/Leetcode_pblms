import java.util.*;
class boyersmore{
    public static void main(String args[]){
        int[] arr = {1,4,4,4,5,2};
        int count =0;
        int n = arr.length;
        int  canditate = -1;
        for(int i = 0;i<n;i++){
            if(count ==0){
                canditate = arr[i];
                count =1;
            }
            else if(arr[i] == canditate){
                count++;
            }
            else{
                count--;
            }
        }
        count = 0;
        for(int i =0;i<n;i++) {
            if (canditate == arr[i]) {
                count++;
            }
        }
        if(count >= n/2){
            System.out.print(canditate+ " " +count);
        }
    }
}