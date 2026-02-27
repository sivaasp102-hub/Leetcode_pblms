class missingnumbers{
    public static void main(String [] args){
        int[] arr = {1,2,3,5};
        int value =1;
        for(int i =0;i<arr.length;i++){
        if(value < arr[i]) {
            break;
        }
        else{
            value = value + arr[i];
        }
        }
        System.out.print(value);
    }
}