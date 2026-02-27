class happynumber{
    public static int squ(int n){
        int temp = n;
        int res =0;
        while (n > 0) {
            int rem = n%10;
            res += rem*rem;
            n = n/10;

        }
        return res;
    }
    public static int process(int n){
        int limit =1;
        int res = 0;
        while(limit<10){
            res = squ(n);
            limit++;
            res = squ(res);
            res = squ(res);
            res = squ(res);

        }
        return res;
    }
    public static void main(String args[]){
        int n = 19;
        int result = process(n);
        System.out.print(result);
    }
}