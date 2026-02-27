import java.util.Arrays;

 class ThreeSumBruteBasic {
    public static void main(String[] args) {
        int[] nums = {-1, 0, 1, 2, -1, -4};
        int n = nums.length;

        // Step 1: Sort the array
        Arrays.sort(nums);

        for (int i = 0; i < n - 2; i++) {
            // Skip duplicates for i
            if (i > 0 && nums[i] == nums[i - 1]) continue;

            for (int j = i + 1; j < n - 1; j++) {
                // Skip duplicates for j
                if (j > i + 1 && nums[j] == nums[j - 1]) continue;

                for (int k = j + 1; k < n; k++) {
                    // Skip duplicates for k
                    if (k > j + 1 && nums[k] == nums[k - 1]) continue;

                    if (nums[i] + nums[j] + nums[k] == 0) {
                        System.out.println(nums[i] + ", " + nums[j] + ", " + nums[k]);
                    }
                }
            }
        }
    }
}
