class krightrottation{
    public static void main(String args[]){
        int[] arr= {1,2,3,4,5,6,7};
        int n = arr.length;
        int k = 3;
        while(k>0) {
            for (int i = n - 1; i > 0; i--) {
                int temp = arr[i];
                arr[i] = arr[i - 1];
                arr[i - 1] = temp;
            }
            k--;
        }
        for(int i:arr){
            System.out.print(i+" ");
        }

    }
}