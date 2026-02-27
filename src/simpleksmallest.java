import java.util.*;

class simpleksmallest {
    public static void main(String[] args) {
        int[] arr = {7, 10, 4, 3, 20, 15};
        int k = 3;

        Arrays.sort(arr);  // Sort the array

        // k-th smallest is at index (k - 1)
        System.out.println("K-th smallest element is: " + arr[k - 1]);
    }
}
