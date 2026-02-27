import java.util.*;
class duplicate{
    public static boolean dup(int[] arr){
        int n = arr.length;
        HashMap<Integer,Boolean> map = new HashMap<>();
        for(int i=0;i<n;i++){
            if(map.containsKey(arr[i])){
                return true;
            }
            map.put(i,true);
        }
        return false;
    }
    public static void main(String args[]){
        int[] arr={1,2,3,4,1};
        boolean s = dup(arr);
        System.out.print(s);
    }
}