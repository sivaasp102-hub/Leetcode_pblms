 class productpairsum {
    public static int sumOfProductPairs(int[] arr) {
        int n = arr.length;
        int sum = 0;

        for (int i = 0; i < n-1; i++) {
            for (int j = i + 1; j < n; j++) {
                sum += arr[i] * arr[j];
            }
        }

        return sum;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        System.out.println("Sum of product of pairs: " + sumOfProductPairs(arr));
    }
}
