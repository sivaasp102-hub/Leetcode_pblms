import java.util.*;
class bruteforce_missing_no{
    public static void main(String[] args){
        int[] arr= {1,2,3,5};
        Set<Integer> sums = new HashSet<>();
        ArrayList<Integer> numsums = new ArrayList<>();
        for(int i =0;i<arr.length;i++){
            numsums.add(arr[i]);
            for(int s: sums){
                numsums.add(s+arr[i]);
            }
            sums.addAll(numsums);
        }
        int missing = 1;
        while(sums.contains(missing)){
            missing++;
        }
        System.out.print(missing);
    }
}