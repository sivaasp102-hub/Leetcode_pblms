import java.util.*;
class twosum{
    public static int[] calc(int[] nums, int target){
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i =0;i<nums.length;i++){
            int compliment = target - nums[i];
            if(map.containsKey(compliment)){
                return new int[]{map.get(compliment),i};
            }
            map.put(nums[i],i);
        }
        return null;
    }
    public static void main(String args[]){
        Scanner s = new Scanner(System.in);
        int n,t;
        System.out.print("Enter the target: ");
        t = s.nextInt();
        System.out.print("Enter the n: ");
        n = s.nextInt();
        int[] nums = new int[n];
        for(int i=0;i<nums.length;i++){
            System.out.print("Enter the Value: "+i +" ");
            nums[i] = s.nextInt();
        }
        int result[] = calc(nums,t);
        if(result!=null){
            System.out.print("Indices: ["+ result[0]+ " , " + result[1] + "]");
        }
        else{
            System.out.print("No numbers to be added to target");
        }
    }
}