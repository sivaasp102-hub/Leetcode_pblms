class watercontainer{
    public static void main(String[] args){
        int[]  height = {5,3,6,7,9,13};
        int w,h;
        int n = height.length;
        int left = 0;
        int max =-1;
        int right = n-1;
        while(left < right){
            w = right - left;
            h = Math.min(height[left], height[right]);
            max = Math.max(max,w*h);
            if(height[left] < height[right]){
                left++;
            }
            else{
                right--;
            }
        }
        System.out.print("max water container area: " + max);
    }
}
