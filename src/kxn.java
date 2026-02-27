import java.util.*;
class kxn{
    public static void sums(int[] arr, int k , int x){
        Arrays.sort(arr);
        int sum =0;
        int n = arr.length;
        HashSet<Integer> set = new HashSet<>();
        for(int i =0;i<n;i++){
            set.add(arr[i]);
        }
        int l = set.size();
        int[] org = set.stream().mapToInt(Integer::intValue).toArray();
        for(int num: org){
            System.out.print(num + " ");
        }
        for(int i =0;i<l;i++){
            if(org[i] > k && org[i] < x){
                sum+= org[i];
            }
        }
        System.out.println(sum);
    }
    public static void main(String args[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter K value: ");
        int k = s.nextInt();
        System.out.print("Enter X value: ");
        int x = s.nextInt();
        System.out.print("Enter N value: ");
        int n = s.nextInt();
        s.nextLine();
        int[] arr = new int[n];
        for(int i =0;i<n;i++){
            arr[i] = s.nextInt();
        }
        sums(arr,k,x);

    }
}