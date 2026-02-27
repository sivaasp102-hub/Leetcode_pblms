class LongestCommonPrefix{
    public static String prefix(String arr[]){
        int currindex = 0;
        String result = "";
        if(arr.length == 0){
            return arr[0];
        }
        while(true) {
            for (int i = 0; i < arr.length - 1; i++) {
                if (currindex >= arr[i].length() || currindex >= arr[i+1].length() || arr[i].charAt(currindex) != arr[i+1].charAt(currindex) ){
                    return result;
                }
            }
            result += arr[0].charAt(currindex);
            currindex++;
        }
    }
    public static void main(String args[]){
        String[] strs = {"hello","hell","hellicopter"};
        System.out.print(prefix(strs));
    }
}