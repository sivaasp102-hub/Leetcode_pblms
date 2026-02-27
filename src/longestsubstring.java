import java.util.*;
class longestsubstring{
    public static void main(String args[]){
        String str = "abcdeecbb";
        int[] arr = new int[256];
        Arrays.fill(arr,-1);
        int start =0;
        int maxlen = 0;
        int n = str.length();
        for(int i =0;i<n;i++){
            char ch = str.charAt(i);
            if(arr[(int)ch] >= start){
                start = arr[(int)ch] +1;
            }
            arr[(int)ch] = i;
            int currentlen = i - start + 1;
            if(currentlen > maxlen){
                 maxlen = currentlen;
            }
        }
        System.out.print(maxlen);
    }
}