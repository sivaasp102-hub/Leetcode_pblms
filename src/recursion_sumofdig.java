class recursion_sumofdig{
    public static int sum(int n){
        if(n == 0){
            return 0;
        }
        int res = (n%10) + sum(n/10);
        return res;
    }

    public static void main(String args[]){
        int n = 1234;
        int result = sum(n);
        System.out.println(result);
    }
}